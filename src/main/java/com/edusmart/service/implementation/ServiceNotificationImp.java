package com.edusmart.service.implementation;

import com.edusmart.modele.entite.Notification;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.repository.NotificationRepository;
import com.edusmart.repository.UtilisateurRepository;
import com.edusmart.service.ServiceNotification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceNotificationImp implements ServiceNotification {

    private final NotificationRepository notificationRepository;
    private final UtilisateurRepository utilisateurRepository;

    @Override
    public List<Notification> obtenirNotifications(String uidFirebase) {
        Utilisateur utilisateur = utilisateurRepository.findByUidFirebase(uidFirebase)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return notificationRepository.findByUtilisateurOrderByDateCreationDesc(utilisateur);
    }
}
