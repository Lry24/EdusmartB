package com.edusmart.modele.dto;

import lombok.*;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SoumissionQuizDTO {
    private Long quizId;
    private Map<Long, String> reponses; // questionId -> reponse choisie
}
