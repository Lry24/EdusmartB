package com.edusmart.controleur;

import com.edusmart.modele.dto.MessageDTO;
import com.edusmart.service.ServiceMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class ControleurMessage {

    private final ServiceMessage serviceMessage;

    @PostMapping
    public ResponseEntity<MessageDTO> envoyerMessage(@RequestBody MessageDTO dto) {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceMessage.envoyerMessage(uid, dto));
    }

    @GetMapping("/conversation/{destinataireId}")
    public ResponseEntity<List<MessageDTO>> obtenirConversation(@PathVariable Long destinataireId) {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceMessage.obtenirConversation(uid, destinataireId));
    }

    @PatchMapping("/{id}/lu")
    public ResponseEntity<Void> marquerCommeLu(@PathVariable Long id) {
        serviceMessage.marquerCommeLu(id);
        return ResponseEntity.noContent().build();
    }
}
