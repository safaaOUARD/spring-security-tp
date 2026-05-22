package ma.fstg.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de l'application Spring Boot.
 * @SpringBootApplication active :
 *   - @Configuration        : classe de configuration
 *   - @EnableAutoConfiguration : configuration automatique Spring Boot
 *   - @ComponentScan        : détection automatique des composants
 */
@SpringBootApplication
public class SecurityTpApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecurityTpApplication.class, args);
    }
}
