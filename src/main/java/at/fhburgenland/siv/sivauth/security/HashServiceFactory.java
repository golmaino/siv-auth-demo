package at.fhburgenland.siv.sivauth.security;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HashServiceFactory {

    private final List<PasswordHashService> services;

    public HashServiceFactory(List<PasswordHashService> services) {
        this.services = services;
    }

    public PasswordHashService get(HashAlgorithm algorithm) {
        return services.stream()
                .filter(s -> s.algorithm() == algorithm)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported algorithm: " + algorithm));
    }
}
