package com.polytech.polytech.controller;

import com.polytech.polytech.Service.CoordonneesService;
import com.polytech.polytech.dto.CoordonneesRequest;
import com.polytech.polytech.dto.CoordonneesResponse;
import com.polytech.polytech.entity.Coordonnees;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coordonnees")
public class CoordonneesController {

    private final CoordonneesService coordonneesService;

    public CoordonneesController(CoordonneesService coordonneesService) {
        this.coordonneesService = coordonneesService;
    }

    @PostMapping("/terrain/{terrainId}")
    public ResponseEntity<CoordonneesResponse> create(
            @PathVariable Integer terrainId,
            @RequestBody CoordonneesRequest request) {
        Coordonnees coordonnees = new Coordonnees();
        coordonnees.setLatitude(request.latitude());
        coordonnees.setLongitude(request.longitude());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toResponse(coordonneesService.create(terrainId, coordonnees)));
    }

    @GetMapping
    public List<CoordonneesResponse> getAll() {
        return coordonneesService.getAll().stream().map(CoordonneesController::toResponse).toList();
    }

    @GetMapping("/terrain/{terrainId}")
    public List<CoordonneesResponse> getByTerrain(@PathVariable Integer terrainId) {
        return coordonneesService.getByTerrain(terrainId).stream()
                .map(CoordonneesController::toResponse).toList();
    }

    @GetMapping("/{id}")
    public CoordonneesResponse getById(@PathVariable Integer id) {
        return toResponse(coordonneesService.getById(id));
    }

    @PutMapping("/{id}")
    public CoordonneesResponse update(
            @PathVariable Integer id,
            @RequestBody CoordonneesRequest request) {
        Coordonnees coordonnees = new Coordonnees();
        coordonnees.setLatitude(request.latitude());
        coordonnees.setLongitude(request.longitude());
        return toResponse(coordonneesService.update(id, coordonnees));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        coordonneesService.delete(id);
    }

    private static CoordonneesResponse toResponse(Coordonnees coordonnees) {
        return new CoordonneesResponse(
                coordonnees.getId(),
                coordonnees.getLatitude(),
                coordonnees.getLongitude(),
                coordonnees.getTerrain().getId());
    }
}
