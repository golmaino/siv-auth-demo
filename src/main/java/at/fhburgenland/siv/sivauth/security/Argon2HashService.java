package at.fhburgenland.siv.sivauth.security;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class Argon2HashService implements PasswordHashService {

    // Parameter bewusst sichtbar → wichtig für Doku
    // saltLength (bytes), hashLength (bytes), parallelism, memory (KB), iterations
    private final Argon2PasswordEncoder encoder =
            new Argon2PasswordEncoder(
                    16,     // salt length (bytes)
                    32,     // hash length (bytes)
                    1,      // parallelism
                    65536,  // memory (KB) => 64 MB
                    3       // iterations
            );

    @Override
    public HashAlgorithm algorithm() {
        return HashAlgorithm.ARGON2;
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
