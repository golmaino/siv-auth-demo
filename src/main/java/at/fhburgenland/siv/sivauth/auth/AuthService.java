package at.fhburgenland.siv.sivauth.auth;

import at.fhburgenland.siv.sivauth.security.HashAlgorithm;
import at.fhburgenland.siv.sivauth.security.HashResult;
import at.fhburgenland.siv.sivauth.security.HashServiceFactory;
import at.fhburgenland.siv.sivauth.security.JwtService;
import at.fhburgenland.siv.sivauth.user.User;
import at.fhburgenland.siv.sivauth.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final HashServiceFactory hashServiceFactory;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, HashServiceFactory hashServiceFactory, JwtService jwtService) {
        this.userRepository = userRepository;
        this.hashServiceFactory = hashServiceFactory;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request) {
        String email = request.email().toLowerCase().trim();

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        var hashService = hashServiceFactory.get(request.algorithm());
        HashResult result = hashService.hashWithTiming(request.password());

        userRepository.save(new User(email, result.hash(), request.algorithm()));

        System.out.println(request.algorithm() + " hash took " + result.durationMillis() + " ms");
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.email().toLowerCase().trim();

        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        var hashService = hashServiceFactory.get(user.getAlgorithm());

        if (!hashService.verify(request.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwtService.createToken(email);
        return new AuthResponse(token);
    }

}
