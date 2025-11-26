package de.ait.training.security;

import de.ait.training.model.TvUser;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class TvSecurityUser implements UserDetails {

    private final TvUser tvUser;

    public TvSecurityUser(TvUser tvUser) {
        this.tvUser = tvUser;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(tvUser.getRole()));
    }

    @Override
    public String getPassword() {
        return tvUser.getPassword();
    }

    @Override
    public String getUsername() {
        return tvUser.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
