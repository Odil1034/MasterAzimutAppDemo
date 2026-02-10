package uz.pdp.masterazimutappdemo.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import javax.swing.*;
import java.util.Optional;

/**
 * @author Baxriddinov Odiljon
 * @since 08/02/2026 12:47
 */
@Configuration
@EnableJpaAuditing
@RequiredArgsConstructor
public class JpaAuditConfig {

    private SessionUser sessionUser;

    @Bean
    public AuditorAware<Long> auditorAware() {
        return () -> Optional.of(sessionUser.getID());
    }
}
