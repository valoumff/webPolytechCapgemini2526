package com.polytech.polytech.Service;

import com.polytech.polytech.entity.Terrain;
import com.polytech.polytech.repository.TerrainRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class TerrainService {

    private final TerrainRepository terrainRepository;

    public TerrainService(TerrainRepository terrainRepository) {
        this.terrainRepository = terrainRepository;
    }

    public Terrain create(Terrain terrain) {
        terrain.setId(null);
        return terrainRepository.save(terrain);
    }

    @Transactional(readOnly = true)
    public Terrain getById(Integer id) {
        return terrainRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Terrain not found with id " + id));
    }

    @Transactional(readOnly = true)
    public List<Terrain> getAll() {
        return terrainRepository.findAll();
    }

    public Terrain update(Integer id, Terrain data) {
        Terrain existing = getById(id);
        existing.setNom(data.getNom());
        existing.setQuantite(data.getQuantite());
        existing.setDescription(data.getDescription());
        return terrainRepository.save(existing);
    }

    public void delete(Integer id) {
        terrainRepository.delete(getById(id));
    }
}