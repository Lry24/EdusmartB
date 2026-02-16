package com.edusmart.service;

import com.edusmart.modele.dto.SoumissionQuizDTO;
import com.edusmart.modele.dto.ResultatQuizDTO;
import com.edusmart.modele.entite.Quiz;
import java.util.List;

public interface ServiceQuiz {
    ResultatQuizDTO soumettreQuiz(String uidFirebase, SoumissionQuizDTO soumissionQuizDTO);

    Integer calculerScore(Long quizId, SoumissionQuizDTO soumission);

    List<Quiz> obtenirQuizParCours(Long coursId);
}
