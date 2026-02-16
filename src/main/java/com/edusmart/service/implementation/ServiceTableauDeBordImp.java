package com.edusmart.service.implementation;

import com.edusmart.modele.dto.ReponseTableauDeBordDTO;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.modele.entite.Note;
import com.edusmart.modele.entite.Tache;
import com.edusmart.repository.*;
import com.edusmart.service.ServiceTableauDeBord;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceTableauDeBordImp implements ServiceTableauDeBord {

    private final UtilisateurRepository utilisateurRepository;
    private final TacheRepository tacheRepository;
    private final NoteRepository noteRepository;
    private final QuizRepository quizRepository;

    @Override
    public List<Tache> obtenirPlanningDuJour(String uidFirebase) {
        Utilisateur utilisateur = getUtilisateur(uidFirebase);
        // Pour l'instant, on retourne les tâches non terminées comme planning
        return tacheRepository.findByEtudiantAndTerminee(utilisateur, false);
    }

    @Override
    public List<Tache> obtenirTachesEnCours(String uidFirebase) {
        Utilisateur utilisateur = getUtilisateur(uidFirebase);
        return tacheRepository.findByEtudiantAndTerminee(utilisateur, false);
    }

    @Override
    public List<?> obtenirQuizProchains(String uidFirebase) {
        // Logique simplifiée : récupérer les quiz de tous les cours
        // Dans une vraie app, on filtrerait par cours suivis par l'étudiant
        return quizRepository.findAll();
    }

    @Override
    public List<ReponseTableauDeBordDTO.ProgressionMatiereDTO> calculerProgressionParMatiere(String uidFirebase) {
        Utilisateur utilisateur = getUtilisateur(uidFirebase);
        List<Note> notes = noteRepository.findByEtudiant(utilisateur);

        return notes.stream()
                .collect(Collectors.groupingBy(n -> n.getMatiere().getNom(),
                        Collectors.averagingDouble(Note::getValeur)))
                .entrySet().stream()
                .map(e -> ReponseTableauDeBordDTO.ProgressionMatiereDTO.builder()
                        .nomMatiere(e.getKey())
                        .progression((e.getValue() / 20.0) * 100.0)
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public ReponseTableauDeBordDTO obtenirDonneesCompletes(String uidFirebase) {
        return ReponseTableauDeBordDTO.builder()
                .planningDuJour(obtenirPlanningDuJour(uidFirebase))
                .tachesEnCours(obtenirTachesEnCours(uidFirebase))
                .quizProchains(obtenirQuizProchains(uidFirebase))
                .progressionParMatiere(calculerProgressionParMatiere(uidFirebase))
                .build();
    }

    private Utilisateur getUtilisateur(String uid) {
        return utilisateurRepository.findByUidFirebase(uid)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }
}
