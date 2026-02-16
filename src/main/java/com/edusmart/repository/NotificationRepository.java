package com.edusmart.repository;

import com.edusmart.modele.entite.Notification;
import com.edusmart.modele.entite.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUtilisateurOrderByDateCreationDesc(Utilisateur utilisateur);

    List<Notification> findByUtilisateurAndLueOrderByDateCreationDesc(Utilisateur utilisateur, boolean lue);
}
