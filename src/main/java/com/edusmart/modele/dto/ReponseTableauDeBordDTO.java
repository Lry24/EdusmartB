package com.edusmart.modele.dto;

import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReponseTableauDeBordDTO {
    private List<?> planningDuJour;
    private List<?> tachesEnCours;
    private List<?> quizProchains;
    private List<ProgressionMatiereDTO> progressionParMatiere;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProgressionMatiereDTO {
        private String nomMatiere;
        private Double progression;
    }
}
