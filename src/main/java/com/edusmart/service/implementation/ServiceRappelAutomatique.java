package com.edusmart.service.implementation;

import com.edusmart.modele.entite.Tache;
import com.edusmart.modele.entite.Notification;
import com.edusmart.modele.enumeration.TypeNotification;
import com.edusmart.repository.TacheRepository;
import com.edusmart.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceRappelAutomatique {

    private final TacheRepository tacheRepository;
    private final NotificationRepository notificationRepository;

    // S'exécute toutes les heures
    @Scheduled(cron = "0 0 * * * *")
    public void verifierEcheancesTaches() {
        LocalDateTime bientot = LocalDateTime.now().plusDays(1);
        List<Tache> tachesUrgetes = tacheRepository.findAll().stream()
                .filter(t -> !t.isTerminee() && t.getDateEcheance() != null && t.getDateEcheance().isBefore(bientot))
                .toList();

        for (Tache tache : tachesUrgetes) {
            notificationRepository.save(Notification.builder()
                    .utilisateur(tache.getEtudiant())
                    .titre("Rappel : Échéance proche")
                    .message("La tâche '" + tache.getTitre() + "' arrive à échéance bientôt.")
                    .type(TypeNotification.RAPPEL)
                    .lue(false)
                    .build());
        }
    }
}
