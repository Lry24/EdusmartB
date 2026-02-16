package com.edusmart.modele.entite;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Matiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String description;
    private String codeCouleur;

    @ManyToOne
    @JoinColumn(name = "enseignant_id")
    private Utilisateur enseignant;
}
