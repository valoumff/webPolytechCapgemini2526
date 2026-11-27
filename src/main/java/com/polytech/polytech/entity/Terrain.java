package com.polytech.polytech.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "terrain")
@Getter @Setter @NoArgsConstructor
public class Terrain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false)
    private Integer quantite;

    @Column(length = 200)
    private String description;

    @OneToMany(mappedBy = "terrain", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Coordonnees> coordonnees = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "terrain")
    private List<Reservation> reservations = new ArrayList<>();
}