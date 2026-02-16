package com.edusmart.service.implementation;

import com.edusmart.modele.dto.SoumissionQuizDTO;
import com.edusmart.modele.dto.ResultatQuizDTO;
import com.edusmart.modele.entite.*;
import com.edusmart.modele.enumeration.TypeNotification;
import com.edusmart.repository.*;
import com.edusmart.service.ServiceQuiz;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ServiceQuizImp implements ServiceQuiz {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final TentativeQuizRepository tentativeQuizRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final NotificationRepository notificationRepository;

    @Override
    public ResultatQuizDTO soumettreQuiz(String uidFirebase, SoumissionQuizDTO soumission) {
        Utilisateur etudiant = utilisateurRepository.findByUidFirebase(uidFirebase)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));

        Quiz quiz = quizRepository.findById(soumission.getQuizId())
                .orElseThrow(() -> new RuntimeException("Quiz non trouvé"));

        int score = calculerScore(quiz.getId(), soumission);
        int maxPoints = quiz.getPointsTotal();

        tentativeQuizRepository.save(TentativeQuiz.builder()
                .etudiant(etudiant)
                .quiz(quiz)
                .score(score)
                .build());

        boolean succes = score >= (maxPoints * 0.5);

        if (!succes) {
            notificationRepository.save(Notification.builder()
                    .utilisateur(etudiant)
                    .titre("Échec au Quiz: " + quiz.getTitre())
                    .message("Votre score est de " + score + "/" + maxPoints
                            + ". Nous vous conseillons de revoir le cours.")
                    .type(TypeNotification.AVERTISSEMENT)
                    .lue(false)
                    .build());
        }

        return ResultatQuizDTO.builder()
                .score(score)
                .pointsTotal(maxPoints)
                .succes(succes)
                .message(succes ? "Félicitations !" : "Continuez vos efforts.")
                .build();
    }

    @Override
    public Integer calculerScore(Long quizId, SoumissionQuizDTO soumission) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz non trouvé"));
        List<Question> questions = questionRepository.findByQuiz(quiz);
        int score = 0;

        Map<Long, String> reponses = soumission.getReponses();
        for (Question q : questions) {
            String reponseEtudiant = reponses.get(q.getId());
            if (reponseEtudiant != null && reponseEtudiant.equals(q.getReponseCorrecte())) {
                score += q.getPoints();
            }
        }
        return score;
    }

    @Override
    public List<Quiz> obtenirQuizParCours(Long coursId) {
        Cours cours = Cours.builder().id(coursId).build(); // Stub for search
        return quizRepository.findByCours(cours);
    }
}
