package com.skimterview.skimterview.auth.service;

import com.skimterview.skimterview.auth.dto.LoginRequest;
import com.skimterview.skimterview.auth.dto.SignupRequest;
import com.skimterview.skimterview.auth.dto.SignupResponse;
import com.skimterview.skimterview.auth.dto.TokenResponse;
import com.skimterview.skimterview.auth.jwt.JwtTokenProvider;
import com.skimterview.skimterview.user.domain.User;
import com.skimterview.skimterview.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional
    public SignupResponse signup(SignupRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }

        User user = User.create(request.username(), passwordEncoder.encode(request.password()));
        User savedUser = userRepository.save(user);

        return SignupResponse.from(savedUser);
    }

    public TokenResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
            .orElseThrow(() -> new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다."));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        String accessToken = jwtTokenProvider.createAccessToken(user.getUsername());
        return TokenResponse.bearer(accessToken);
    }
}
