package dev.api.auth;

import dev.api.security.JwtService;
import dev.api.user.AppUserRepository;
import jakarta.validation.Valid;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController @RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager am;
    private final JwtService jwt;
    private final AppUserRepository users;

    public AuthController(AuthenticationManager am, JwtService jwt, AppUserRepository users){
        this.am = am; this.jwt = jwt; this.users = users;
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest req){
        Authentication auth = am.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        var u = users.findByUserEmail(req.email()).orElseThrow();
        String token = jwt.generate(u.getUserEmail(), Map.of("uid", u.getId(), "name", u.getUserName()));
        return new TokenResponse(token);
    }
}
