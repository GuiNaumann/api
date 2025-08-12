package dev.api.security;

import dev.api.user.AppUserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final AppUserRepository repo;
    public CustomUserDetailsService(AppUserRepository repo){ this.repo = repo; }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var u = repo.findByUserEmail(email).orElseThrow(() -> new UsernameNotFoundException("not found"));
        return User.withUsername(u.getUserEmail())
                .password(u.getPasswordHash()) // precisa estar com BCrypt
                .roles("USER").build();
    }
}
