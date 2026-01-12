package at.fhburgenland.siv.sivauth.security;

public interface PasswordHashService {
    HashAlgorithm algorithm();
    HashResult hashWithTiming(String rawPassword);
    boolean verify(String rawPassword, String storedHash);
}
