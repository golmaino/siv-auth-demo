package at.fhburgenland.siv.sivauth.auth;

import at.fhburgenland.siv.sivauth.security.HashAlgorithm;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank @Email String email,
        @NotBlank String password,
        HashAlgorithm algorithm
) {}
