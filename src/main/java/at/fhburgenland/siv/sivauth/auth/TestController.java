package at.fhburgenland.siv.sivauth.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test/secure")
    public ResponseEntity<String> secure(Authentication auth) {
        return ResponseEntity.ok("Hello " + auth.getName() + ", secured endpoint reached!");
    }
}
