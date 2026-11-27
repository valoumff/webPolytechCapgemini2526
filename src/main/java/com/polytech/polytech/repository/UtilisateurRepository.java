package com.polytech.polytech.repository;

import com.polytech.polytech.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {

    Optional<Utilisateur> findByUsername(String username);

    Optional<Utilisateur> findByMail(String mail);

    boolean existsByUsername(String username);

    boolean existsByMail(String mail);
}