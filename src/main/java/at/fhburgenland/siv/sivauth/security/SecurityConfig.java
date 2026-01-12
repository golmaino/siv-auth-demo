package at.fhburgenland.siv.sivauth.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // WICHTIG: kein Basic-Auth Popup, kein Form-Login
                .httpBasic(basic -> basic.disable())
                .formLogin(form -> form.disable())

                .authorizeHttpRequests(auth -> auth
                        // ✅ Static Frontend erlauben
                        .requestMatchers(
                                "/", "/index.html", "/favicon.ico",
                                "/**/*.css", "/**/*.js",
                                "/**/*.png", "/**/*.jpg", "/**/*.jpeg", "/**/*.svg",
                                "/**/*.woff", "/**/*.woff2"
                        ).permitAll()

                        // ✅ Dev: H2 Console erlauben
                        .requestMatchers("/h2-console/**").permitAll()

                        // ✅ Öffentliche Auth/Benchmark APIs
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/benchmark/**").permitAll()

                        // ✅ Alles andere braucht JWT
                        .anyRequest().authenticated()
                )

                // JWT Filter aktivieren
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)

                // Wenn nicht eingeloggt -> 401
                .exceptionHandling(e ->
                        e.authenticationEntryPoint((req, res, ex) ->
                                res.setStatus(HttpStatus.UNAUTHORIZED.value()))
                );

        return http.build();
    }
}
