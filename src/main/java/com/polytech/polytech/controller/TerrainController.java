package com.polytech.polytech.controller;

import com.polytech.polytech.Service.TerrainService;
import com.polytech.polytech.dto.TerrainRequest;
import com.polytech.polytech.dto.TerrainResponse;
import com.polytech.polytech.entity.Terrain;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/terrains")
public class TerrainController {

    private final TerrainService terrainService;

    public TerrainController(TerrainService terrainService) {
        this.terrainService = terrainService;
    }

    @PostMapping
    public ResponseEntity<TerrainResponse> create(@RequestBody TerrainRequest request) {
        Terrain terrain = new Terrain();
        terrain.setNom(request.nom());
        terrain.setQuantite(request.quantite());
        terrain.setDescription(request.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(terrainService.create(terrain)));
    }

    @GetMapping
    public List<TerrainResponse> getAll() {
        return terrainService.getAll().stream().map(TerrainController::toResponse).toList();
    }

    @GetMapping("/{id}")
    public TerrainResponse getById(@PathVariable Integer id) {
        return toResponse(terrainService.getById(id));
    }

    @PutMapping("/{id}")
    public TerrainResponse update(@PathVariable Integer id, @RequestBody TerrainRequest request) {
        Terrain terrain = new Terrain();
        terrain.setNom(request.nom());
        terrain.setQuantite(request.quantite());
        terrain.setDescription(request.description());
        return toResponse(terrainService.update(id, terrain));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        terrainService.delete(id);
    }

    private static TerrainResponse toResponse(Terrain terrain) {
        return new TerrainResponse(terrain.getId(), terrain.getNom(), terrain.getQuantite(), terrain.getDescription());
    }
}
