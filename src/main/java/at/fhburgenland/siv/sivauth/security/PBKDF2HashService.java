package at.fhburgenland.siv.sivauth.security;

import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PBKDF2HashService implements PasswordHashService {

    private final Pbkdf2PasswordEncoder encoder =
            new Pbkdf2PasswordEncoder(
                    "",         // secret / pepper
                    16,         // salt length (bytes)
                    185_000,    // iterations
                    256         // hash width (bits)
            );

    @Override
    public HashAlgorithm algorithm() {
        return HashAlgorithm.PBKDF2;
    }

    @Override
    public HashResult hashWithTiming(String rawPassword) {
        long start = System.nanoTime();
        String hash = encoder.encode(rawPassword);
        long end = System.nanoTime();
        return new HashResult(hash, (end - start) / 1_000_000);
    }

    @Override
    public boolean verify(String rawPassword, String storedHash) {
        return encoder.matches(rawPassword, storedHash);
    }
}
