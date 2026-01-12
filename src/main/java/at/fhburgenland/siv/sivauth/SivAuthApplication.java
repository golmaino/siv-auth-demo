package at.fhburgenland.siv.sivauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "at.fhburgenland.siv.sivauth")
@EnableJpaRepositories(basePackages = "at.fhburgenland.siv.sivauth")
public class SivAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(SivAuthApplication.class, args);
    }
}
