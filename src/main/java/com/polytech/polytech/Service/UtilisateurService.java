package com.polytech.polytech.Service;

import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.repository.UtilisateurRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Utilisateur create(Utilisateur utilisateur) {
        if (utilisateurRepository.existsByUsername(utilisateur.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }
        if (utilisateurRepository.existsByMail(utilisateur.getMail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already used");
        }
        utilisateur.setId(null);
        utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        return utilisateurRepository.save(utilisateur);
    }

    @Transactional(readOnly = true)
    public Utilisateur getById(Integer id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Utilisateur not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<Utilisateur> getAll() {
        return utilisateurRepository.findAll();
    }

    public Utilisateur update(Integer id, Utilisateur data) {
        Utilisateur existing = getById(id);

        utilisateurRepository.findByUsername(data.getUsername())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> { throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "Username already taken"); });

        utilisateurRepository.findByMail(data.getMail())
                .filter(u -> !u.getId().equals(id))
                .ifPresent(u -> { throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "Email already used"); });

        existing.setNom(data.getNom());
        existing.setPrenom(data.getPrenom());
        existing.setMail(data.getMail());
        existing.setUsername(data.getUsername());

        if (data.getPassword() != null && !data.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(data.getPassword()));
        }
        return utilisateurRepository.save(existing);
    }

    public void delete(Integer id) {
        utilisateurRepository.delete(getById(id));
    }
}