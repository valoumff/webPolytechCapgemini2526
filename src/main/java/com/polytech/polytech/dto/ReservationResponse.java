package com.polytech.polytech.dto;

import java.time.LocalDateTime;

public record ReservationResponse(
        Integer id,
        Integer utilisateurId,
        Integer terrainId,
        Integer reservation,
        LocalDateTime dateDebut,
        LocalDateTime dateFin) {
}
