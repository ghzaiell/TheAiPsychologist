package org.example.authservice.controllers;

import lombok.AllArgsConstructor;
import org.example.authservice.entities.LoginRequest;
import org.example.authservice.entities.Utilisateur;
import org.example.authservice.security.JwtUtil;
import org.example.authservice.services.UtilisateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private UtilisateurService utilisateurService;
    private JwtUtil jwtUtil;
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public Utilisateur register(@RequestBody Utilisateur utilisateur) throws Exception {
        return utilisateurService.register(utilisateur);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) throws Exception {
        String username = request.getUsername();
        String password = request.getPassword();

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            System.out.println("Authentication successful for: " + authentication.getName());

            UserDetails user = utilisateurService.loadUserByUsername(username);Map<String, String> map = new HashMap<>();

            List<String> roles = user.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority) // transforme en String
                    .toList();

            map.put("token", jwtUtil.generateToken(user.getUsername() , roles));
            return new ResponseEntity<>(map, HttpStatus.OK);
        } catch (AuthenticationException e) {
            System.out.println("Authentication failed: " + e.getMessage());
            return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
        }
    }

}