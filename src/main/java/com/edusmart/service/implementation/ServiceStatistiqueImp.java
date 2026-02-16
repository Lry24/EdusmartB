package com.edusmart.service.implementation;

import com.edusmart.modele.dto.StatistiqueDTO;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.modele.entite.Note;
import com.edusmart.modele.enumeration.TypeNotification;
import com.edusmart.modele.entite.Notification;
import com.edusmart.repository.NoteRepository;
import com.edusmart.repository.UtilisateurRepository;
import com.edusmart.repository.NotificationRepository;
import com.edusmart.service.ServiceStatistique;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceStatistiqueImp implements ServiceStatistique {

    private final NoteRepository noteRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final NotificationRepository notificationRepository;

    @Override
    public Map<String, Double> obtenirMoyenneParMatiere(String uidFirebase) {
        Utilisateur etudiant = getUtilisateur(uidFirebase);
        List<Note> notes = noteRepository.findByEtudiant(etudiant);

        return notes.stream()
                .collect(Collectors.groupingBy(n -> n.getMatiere().getNom(),
                        Collectors.averagingDouble(Note::getValeur)));
    }

    @Override
    public Map<String, Double> comparaisonHebdomadaire(String uidFirebase) {
        return calculerProgression(uidFirebase, 7);
    }

    @Override
    public Map<String, Double> comparaisonMensuelle(String uidFirebase) {
        return calculerProgression(uidFirebase, 30);
    }

    private Map<String, Double> calculerProgression(String uidFirebase, int jours) {
        Utilisateur etudiant = getUtilisateur(uidFirebase);
        LocalDateTime maintenant = LocalDateTime.now();
        LocalDateTime debutPeriodeActuelle = maintenant.minusDays(jours);
        LocalDateTime debutPeriodePrecedente = maintenant.minusDays(jours * 2);

        List<Note> notesActuelles = noteRepository.findByEtudiantAndDateEvaluationBetween(etudiant,
                debutPeriodeActuelle, maintenant);
        List<Note> notesPrecedentes = noteRepository.findByEtudiantAndDateEvaluationBetween(etudiant,
                debutPeriodePrecedente, debutPeriodeActuelle);

        double moyenneActuelle = notesActuelles.stream().mapToDouble(Note::getValeur).average().orElse(0.0);
        double moyennePrecedente = notesPrecedentes.stream().mapToDouble(Note::getValeur).average().orElse(0.0);

        double progression = 0.0;
        if (moyennePrecedente > 0) {
            progression = ((moyenneActuelle - moyennePrecedente) / moyennePrecedente) * 100.0;
        } else if (moyenneActuelle > 0) {
            progression = 100.0;
        }

        Map<String, Double> resultat = new HashMap<>();
        resultat.put("Progression", Math.round(progression * 100.0) / 100.0);
        return resultat;
    }

    @Override
    public StatistiqueDTO genererDonneesGraphique(String uidFirebase) {
        Utilisateur etudiant = getUtilisateur(uidFirebase);
        Map<String, Double> moyennes = obtenirMoyenneParMatiere(uidFirebase);

        double moyenneGenerale = moyennes.values().stream().mapToDouble(d -> d).average().orElse(0.0);

        if (moyenneGenerale < 10 && !moyennes.isEmpty()) {
            notificationRepository.save(Notification.builder()
                    .utilisateur(etudiant)
                    .titre("Alerte Performance")
                    .message("Votre moyenne générale est en baisse.")
                    .type(TypeNotification.AVERTISSEMENT)
                    .lue(false)
                    .build());
        }

        return StatistiqueDTO.builder()
                .moyenneGenerale(Math.round(moyenneGenerale * 100.0) / 100.0)
                .moyennesParMatiere(moyennes)
                .progressionHebdomadaire(comparaisonHebdomadaire(uidFirebase))
                .conseilPerformance(moyenneGenerale > 15 ? "Excellent !"
                        : moyenneGenerale >= 10 ? "Continuez vos efforts." : "Session de tutorat recommandée.")
                .build();
    }

    private Utilisateur getUtilisateur(String uid) {
        return utilisateurRepository.findByUidFirebase(uid)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }
}
