package com.example.challengeclientes.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import java.util.Optional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditor")
public class AuditoriaConfig {
  @Bean
  public AuditorAware<String> auditor() {
    return () -> {
      Authentication a = SecurityContextHolder.getContext().getAuthentication();
      if (a == null || !a.isAuthenticated()) return Optional.of("sistema");
      return Optional.ofNullable(a.getName());
    };
  }
}
