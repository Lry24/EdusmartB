package com.edusmart.modele.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatiereDTO {
    private Long id;
    private String nom;
    private String description;
    private String codeCouleur;
    private Long enseignantId;
    private String nomEnseignant;
}
