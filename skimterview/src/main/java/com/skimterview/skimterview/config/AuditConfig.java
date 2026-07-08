package com.skimterview.skimterview.config;

import java.util.Optional;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing()
public class AuditConfig {

    @Bean
    public AuditorAware<Long> auditorProvider() {
        return () -> Optional.of(0L);
    }
}
