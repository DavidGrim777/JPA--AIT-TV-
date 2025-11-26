package de.ait.training.config;


import de.ait.training.model.TvUser;
import de.ait.training.repository.TvUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitData {
    @Bean
    CommandLineRunner initUsers(TvUserRepository tvUserRepository,
                                PasswordEncoder passwordEncoder) {
       return args -> {
           if (tvUserRepository.count() == 0) {
               String userPassword = passwordEncoder.encode("user123");
               String adminPassword = passwordEncoder.encode("admin123");

               TvUser tvUser = new TvUser("user", userPassword, "ROLE_USER");
               TvUser adminUser = new TvUser("admin", adminPassword, "ROLE_ADMIN");

               tvUserRepository.save(tvUser);
               tvUserRepository.save(adminUser);
           }
       };
    }
}
