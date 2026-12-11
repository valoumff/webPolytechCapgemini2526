package com.polytech.polytech.controller;

import com.polytech.polytech.Service.UtilisateurService;
import com.polytech.polytech.dto.UtilisateurRequest;
import com.polytech.polytech.dto.UtilisateurResponse;
import com.polytech.polytech.entity.Utilisateur;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @PostMapping
    public ResponseEntity<UtilisateurResponse> create(@RequestBody UtilisateurRequest request) {
        System.out.println(request);
        Utilisateur utilisateur = toEntity(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(utilisateurService.create(utilisateur)));
    }

    @GetMapping
    public List<UtilisateurResponse> getAll() {
        return utilisateurService.getAll().stream().map(UtilisateurController::toResponse).toList();
    }

    @GetMapping("/{id}")
    public UtilisateurResponse getById(@PathVariable Integer id) {
        return toResponse(utilisateurService.getById(id));
    }

    @PutMapping("/{id}")
    public UtilisateurResponse update(@PathVariable Integer id, @RequestBody UtilisateurRequest request) {
        return toResponse(utilisateurService.update(id, toEntity(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        utilisateurService.delete(id);
    }

    private static Utilisateur toEntity(UtilisateurRequest request) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(request.nom());
        utilisateur.setPrenom(request.prenom());
        utilisateur.setMail(request.mail());
        utilisateur.setUsername(request.username());
        utilisateur.setPassword(request.password());
        return utilisateur;
    }

    private static UtilisateurResponse toResponse(Utilisateur utilisateur) {
        return new UtilisateurResponse(
                utilisateur.getId(),
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getMail(),
                utilisateur.getUsername());
    }
}
