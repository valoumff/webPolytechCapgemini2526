package com.polytech.polytech.Service;

import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.entity.Terrain;
import com.polytech.polytech.entity.Utilisateur;
import com.polytech.polytech.repository.ReservationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UtilisateurService utilisateurService;
    private final TerrainService terrainService;

    public ReservationService(
            ReservationRepository reservationRepository,
            UtilisateurService utilisateurService,
            TerrainService terrainService) {
        this.reservationRepository = reservationRepository;
        this.utilisateurService = utilisateurService;
        this.terrainService = terrainService;
    }

    public Reservation create(Integer utilisateurId, Integer terrainId, Reservation data) {
        validateDates(data.getDateDebut(), data.getDateFin());

        Utilisateur utilisateur = utilisateurService.getById(utilisateurId);
        Terrain terrain = terrainService.getById(terrainId);

        if (reservationRepository.existsOverlap(terrainId, data.getDateDebut(), data.getDateFin())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Terrain already booked for this period");
        }

        data.setId(null);
        data.setUtilisateur(utilisateur);
        data.setTerrain(terrain);
        return reservationRepository.save(data);
    }

    @Transactional(readOnly = true)
    public Reservation getById(Integer id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Reservation not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Reservation> getByUtilisateur(Integer utilisateurId) {
        return reservationRepository.findByUtilisateurId(utilisateurId);
    }

    @Transactional(readOnly = true)
    public List<Reservation> getByTerrain(Integer terrainId) {
        return reservationRepository.findByTerrainId(terrainId);
    }

    public Reservation update(Integer id, Reservation data) {
        Reservation existing = getById(id);
        validateDates(data.getDateDebut(), data.getDateFin());

        if (reservationRepository.existsOverlapExcluding(
                existing.getTerrain().getId(), id, data.getDateDebut(), data.getDateFin())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Terrain already booked for this period");
        }

        existing.setReservation(data.getReservation());
        existing.setDateDebut(data.getDateDebut());
        existing.setDateFin(data.getDateFin());
        return reservationRepository.save(existing);
    }

    public void delete(Integer id) {
        reservationRepository.delete(getById(id));
    }

    private void validateDates(LocalDateTime debut, LocalDateTime fin) {
        if (debut == null || fin == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dates are required");
        }
        if (!debut.isBefore(fin)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "date_debut must be before date_fin");
        }
    }
}