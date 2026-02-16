package com.edusmart.modele.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResultatQuizDTO {
    private Integer score;
    private Integer pointsTotal;
    private boolean succes;
    private String message;
}
