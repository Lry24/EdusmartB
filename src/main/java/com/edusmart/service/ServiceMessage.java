package com.edusmart.service;

import com.edusmart.modele.dto.MessageDTO;
import java.util.List;

public interface ServiceMessage {
    MessageDTO envoyerMessage(String uidFirebase, MessageDTO messageDTO);

    List<MessageDTO> obtenirConversation(String uidFirebase, Long destinataireId);

    void marquerCommeLu(Long messageId);
}
