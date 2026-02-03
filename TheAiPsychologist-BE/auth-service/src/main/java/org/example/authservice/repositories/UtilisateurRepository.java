package org.example.authservice.repositories;

import org.example.authservice.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    public Optional<Utilisateur> findByUsername(String username);
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
