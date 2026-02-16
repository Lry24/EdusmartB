package com.edusmart.modele.dto;

import com.edusmart.modele.enumeration.NiveauPriorite;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TacheDTO {
    private Long id;
    private String titre;
    private String description;
    private LocalDateTime dateEcheance;
    private NiveauPriorite priorite;
    private Long matiereId;
    private String nomMatiere;
    private boolean terminee;
}
