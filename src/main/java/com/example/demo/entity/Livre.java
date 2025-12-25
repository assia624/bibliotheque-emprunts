package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Livre {

    public static StatutLivre StatutLivre;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String titre;
    private String auteur;
    private LocalDateTime date ;
    private String isbn;
    @Enumerated(EnumType.STRING)
    private StatutLivre statut = StatutLivre.DISPONIBLE;
    @OneToMany(mappedBy = "livre")
    private List<Emprunt> emprunts;
    @ManyToOne
    private Utilisateur utilisateur;
}
