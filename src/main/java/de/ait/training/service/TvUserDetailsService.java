package de.ait.training.service;

import de.ait.training.model.TvUser;
import de.ait.training.repository.TvUserRepository;
import de.ait.training.security.TvSecurityUser;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class TvUserDetailsService implements UserDetailsService {

    private final TvUserRepository tvUserRepository;

    public TvUserDetailsService(TvUserRepository tvUserRepository) {
        this.tvUserRepository = tvUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        TvUser user = tvUserRepository.findByUsername(username).orElseThrow(() ->  new UsernameNotFoundException("User not found " + username));
        return new TvSecurityUser(user);
    }
}
