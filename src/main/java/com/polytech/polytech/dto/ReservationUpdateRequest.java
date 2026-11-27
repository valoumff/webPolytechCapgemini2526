package com.polytech.polytech.dto;

import java.time.LocalDateTime;

public record ReservationUpdateRequest(
        Integer reservation,
        LocalDateTime dateDebut,
        LocalDateTime dateFin) {
}
