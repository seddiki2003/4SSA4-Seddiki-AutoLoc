package tn.esprit.tic.ssa.autoloc.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Active le support des traitements planifiés de Spring.
 *
 * <p>Sans {@code @EnableScheduling}, les méthodes annotées {@code @Scheduled}
 * ne sont jamais déclenchées par le conteneur.</p>
 */
@Configuration
@EnableScheduling
public class SchedulingConfig {
}
