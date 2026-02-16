package com.edusmart.repository;

import com.edusmart.modele.entite.Message;
import com.edusmart.modele.entite.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByDestinataireOrderByDateEnvoiDesc(Utilisateur destinataire);

    List<Message> findByExpediteurAndDestinataireOrDestinataireAndExpediteur(
            Utilisateur e1, Utilisateur d1, Utilisateur e2, Utilisateur d2);
}
