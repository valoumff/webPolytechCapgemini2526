package com.polytech.polytech.repository;

import com.polytech.polytech.entity.Reservation;
import com.polytech.polytech.entity.Terrain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    List<Reservation> findByUtilisateurId(Integer utilisateurId);

    List<Reservation> findByTerrainId(Integer terrainId);

    // Reservations of a terrain that intersect a given period
    List<Reservation> findByTerrainIdAndDateDebutLessThanAndDateFinGreaterThan(
            Integer terrainId, LocalDateTime fin, LocalDateTime debut);

    // True if the terrain is already booked during [debut, fin)
    @Query("""
           select count(r) > 0 from Reservation r
           where r.terrain.id = :terrainId
             and r.dateDebut < :fin
             and r.dateFin > :debut
           """)
    boolean existsOverlap(@Param("terrainId") Integer terrainId,
                          @Param("debut") LocalDateTime debut,
                          @Param("fin") LocalDateTime fin);

    @Query("select distinct r.terrain from Reservation r where r.utilisateur.id = :utilisateurId")
    List<Terrain> findDistinctTerrainsByUtilisateurId(@Param("utilisateurId") Integer utilisateurId);

    @Query("""
       select count(r) > 0 from Reservation r
       where r.terrain.id = :terrainId
         and r.id <> :excludedId
         and r.dateDebut < :fin
         and r.dateFin > :debut
       """)
    boolean existsOverlapExcluding(@Param("terrainId") Integer terrainId,
                                   @Param("excludedId") Integer excludedId,
                                   @Param("debut") LocalDateTime debut,
                                   @Param("fin") LocalDateTime fin);
}