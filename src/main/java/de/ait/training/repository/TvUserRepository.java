package de.ait.training.repository;

import de.ait.training.model.TvUser;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TvUserRepository extends JpaRepository<TvUser, Long> {
    Optional<TvUser> findByUsername(String username);
}
