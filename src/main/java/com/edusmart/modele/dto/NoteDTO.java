package com.edusmart.modele.dto;

import com.edusmart.modele.enumeration.TypeNote;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoteDTO {
    private Long id;
    private Long etudiantId;
    private Long matiereId;
    private String nomMatiere;
    private Double valeur;
    private TypeNote type;
    private LocalDateTime dateEvaluation;
}
