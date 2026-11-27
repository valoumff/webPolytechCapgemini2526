package com.polytech.polytech.repository;

import com.polytech.polytech.entity.Coordonnees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoordonneesRepository extends JpaRepository<Coordonnees, Integer> {

    List<Coordonnees> findByTerrainId(Integer terrainId);

    void deleteByTerrainId(Integer terrainId);
}