package com.polytech.polytech.dto;

public record UtilisateurRequest(
        String nom,
        String prenom,
        String mail,
        String username,
        String password) {
}
