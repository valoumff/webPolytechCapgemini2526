package com.polytech.polytech.Service;

import com.polytech.polytech.entity.Coordonnees;
import com.polytech.polytech.entity.Terrain;
import com.polytech.polytech.repository.CoordonneesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class CoordonneesService {

    private final CoordonneesRepository coordonneesRepository;
    private final TerrainService terrainService;

    public CoordonneesService(CoordonneesRepository coordonneesRepository, TerrainService terrainService) {
        this.coordonneesRepository = coordonneesRepository;
        this.terrainService = terrainService;
    }

    public Coordonnees create(Integer terrainId, Coordonnees coordonnees) {
        Terrain terrain = terrainService.getById(terrainId);
        coordonnees.setId(null);
        coordonnees.setTerrain(terrain);
        return coordonneesRepository.save(coordonnees);
    }

    @Transactional(readOnly = true)
    public Coordonnees getById(Integer id) {
        return coordonneesRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Coordonnees not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<Coordonnees> getAll() {
        return coordonneesRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Coordonnees> getByTerrain(Integer terrainId) {
        return coordonneesRepository.findByTerrainId(terrainId);
    }

    public Coordonnees update(Integer id, Coordonnees data) {
        Coordonnees existing = getById(id);
        existing.setLatitude(data.getLatitude());
        existing.setLongitude(data.getLongitude());
        return coordonneesRepository.save(existing);
    }

    public void delete(Integer id) {
        coordonneesRepository.delete(getById(id));
    }
}