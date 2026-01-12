package at.fhburgenland.siv.sivauth.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class BcryptHashService implements PasswordHashService {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @Override
    public HashAlgorithm algorithm() {
        return HashAlgorithm.BCRYPT;
    }

    @Override
    public HashResult hashWithTiming(String rawPassword) {
        long start = System.nanoTime();
        String h = encoder.encode(rawPassword);
        long end = System.nanoTime();
        return new HashResult(h, (end - start) / 1_000_000);
    }

    @Override
    public boolean verify(String rawPassword, String storedHash) {
        return encoder.matches(rawPassword, storedHash);
    }
}
