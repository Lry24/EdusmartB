package com.edusmart.modele.dto;

import lombok.*;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatistiqueDTO {
    private Double moyenneGenerale;
    private Map<String, Double> moyennesParMatiere;
    private Map<String, Double> progressionHebdomadaire;
    private String conseilPerformance;
}
