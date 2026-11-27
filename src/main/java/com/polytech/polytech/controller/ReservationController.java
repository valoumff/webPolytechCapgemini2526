package com.polytech.polytech.controller;

import com.polytech.polytech.Service.ReservationService;
import com.polytech.polytech.dto.ReservationCreateRequest;
import com.polytech.polytech.dto.ReservationResponse;
import com.polytech.polytech.dto.ReservationUpdateRequest;
import com.polytech.polytech.entity.Reservation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ResponseEntity<ReservationResponse> create(@RequestBody ReservationCreateRequest request) {
        Reservation reservation = new Reservation();
        reservation.setReservation(request.reservation());
        reservation.setDateDebut(request.dateDebut());
        reservation.setDateFin(request.dateFin());
        Reservation created = reservationService.create(
                request.utilisateurId(), request.terrainId(), reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(created));
    }

    @GetMapping
    public List<ReservationResponse> getAll() {
        return reservationService.getAll().stream().map(ReservationController::toResponse).toList();
    }

    @GetMapping("/{id}")
    public ReservationResponse getById(@PathVariable Integer id) {
        return toResponse(reservationService.getById(id));
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public List<ReservationResponse> getByUtilisateur(@PathVariable Integer utilisateurId) {
        return reservationService.getByUtilisateur(utilisateurId).stream()
                .map(ReservationController::toResponse).toList();
    }

    @GetMapping("/terrain/{terrainId}")
    public List<ReservationResponse> getByTerrain(@PathVariable Integer terrainId) {
        return reservationService.getByTerrain(terrainId).stream()
                .map(ReservationController::toResponse).toList();
    }

    @PutMapping("/{id}")
    public ReservationResponse update(
            @PathVariable Integer id,
            @RequestBody ReservationUpdateRequest request) {
        Reservation reservation = new Reservation();
        reservation.setReservation(request.reservation());
        reservation.setDateDebut(request.dateDebut());
        reservation.setDateFin(request.dateFin());
        return toResponse(reservationService.update(id, reservation));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        reservationService.delete(id);
    }

    private static ReservationResponse toResponse(Reservation reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getUtilisateur().getId(),
                reservation.getTerrain().getId(),
                reservation.getReservation(),
                reservation.getDateDebut(),
                reservation.getDateFin());
    }
}
