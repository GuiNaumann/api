package dev.api.common;

import dev.api.user.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {
    private final AppUserRepository repo;
    public CurrentUser(AppUserRepository repo){ this.repo = repo; }

    public AppUser require(Authentication auth){
        String email = auth.getName();
        return repo.findByUserEmail(email).orElseThrow();
    }
}
