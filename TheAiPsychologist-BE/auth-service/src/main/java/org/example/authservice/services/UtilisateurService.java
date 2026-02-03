package org.example.authservice.services;

import lombok.AllArgsConstructor;
import org.example.authservice.entities.Utilisateur;
import org.example.authservice.repositories.UtilisateurRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class UtilisateurService implements UserDetailsService {
    UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;


      // CREATE / REGISTER USER
    public Utilisateur register(Utilisateur utilisateur) {

        if (utilisateurRepository.existsByUsername(utilisateur.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // Hash password
        utilisateur.setPassword(
                passwordEncoder.encode(utilisateur.getPassword())
        );

        // Default role if not provided
        if (utilisateur.getRole() == null) {
            utilisateur.setRole("ROLE_USER");
        }

        return utilisateurRepository.save(utilisateur);
    }


      // READ

    public Utilisateur getById(Integer id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Utilisateur getByUsername(String username) {
        return utilisateurRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Utilisateur> getAllUsers() {
        return utilisateurRepository.findAll();
    }


      // DELETE

    public void delete(Integer id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        utilisateurRepository.deleteById(id);
    }


    //load
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Utilisateur utilisateur =  getByUsername(username);
        return new User(
            utilisateur.getUsername(),
            utilisateur.getPassword(), Collections.singletonList(new SimpleGrantedAuthority(utilisateur.getRole())));
    }


}



