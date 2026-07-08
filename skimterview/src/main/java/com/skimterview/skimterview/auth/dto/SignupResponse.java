package com.skimterview.skimterview.auth.dto;

import com.skimterview.skimterview.user.domain.User;

public record SignupResponse(
    Long id,
    String username
) {

    public static SignupResponse from(User user) {
        return new SignupResponse(user.getId(), user.getUsername());
    }
}
