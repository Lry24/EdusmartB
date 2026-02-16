package com.edusmart.service.implementation;

import com.edusmart.modele.dto.MessageDTO;
import com.edusmart.modele.entite.Message;
import com.edusmart.modele.entite.Utilisateur;
import com.edusmart.repository.MessageRepository;
import com.edusmart.repository.UtilisateurRepository;
import com.edusmart.service.ServiceMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceMessageImp implements ServiceMessage {

        private final MessageRepository messageRepository;
        private final UtilisateurRepository utilisateurRepository;
        private final SimpMessagingTemplate messagingTemplate;

        @Override
        public MessageDTO envoyerMessage(String uidFirebase, MessageDTO messageDTO) {
                Utilisateur expediteur = utilisateurRepository.findByUidFirebase(uidFirebase)
                                .orElseThrow(() -> new RuntimeException("Expéditeur non trouvé"));
                Utilisateur destinataire = utilisateurRepository.findById(messageDTO.getDestinataireId())
                                .orElseThrow(() -> new RuntimeException("Destinataire non trouvé"));

                Message message = Message.builder()
                                .expediteur(expediteur)
                                .destinataire(destinataire)
                                .contenu(messageDTO.getContenu())
                                .dateEnvoi(LocalDateTime.now())
                                .lu(false)
                                .build();

                message = messageRepository.save(message);

                MessageDTO reponseDTO = mapperVersDTO(message);

                // Envoyer via WebSocket
                messagingTemplate.convertAndSendToUser(
                                destinataire.getUidFirebase(), "/queue/messages", reponseDTO);

                return reponseDTO;
        }

        @Override
        public List<MessageDTO> obtenirConversation(String uidFirebase, Long destinataireId) {
                Utilisateur utilisateur = utilisateurRepository.findByUidFirebase(uidFirebase)
                                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
                Utilisateur autre = utilisateurRepository.findById(destinataireId)
                                .orElseThrow(() -> new RuntimeException("Autre utilisateur non trouvé"));

                List<Message> messages = messageRepository.findByExpediteurAndDestinataireOrDestinataireAndExpediteur(
                                utilisateur, autre, utilisateur, autre);

                return messages.stream()
                                .map(this::mapperVersDTO)
                                .toList();
        }

        private MessageDTO mapperVersDTO(Message message) {
                return MessageDTO.builder()
                                .id(message.getId())
                                .expediteurId(message.getExpediteur().getId())
                                .nomExpediteur(message.getExpediteur().getNom())
                                .destinataireId(message.getDestinataire().getId())
                                .nomDestinataire(message.getDestinataire().getNom())
                                .contenu(message.getContenu())
                                .dateEnvoi(message.getDateEnvoi())
                                .lu(message.isLu())
                                .build();
        }

        @Override
        public void marquerCommeLu(Long messageId) {
                Message message = messageRepository.findById(messageId)
                                .orElseThrow(() -> new RuntimeException("Message non trouvé"));
                message.setLu(true);
                messageRepository.save(message);
        }
}
