package com.polytech.polytech.dto;

public record UtilisateurResponse(
        Integer id,
        String nom,
        String prenom,
        String mail,
        String username) {
}
