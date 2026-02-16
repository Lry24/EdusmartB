package com.edusmart.controleur;

import com.edusmart.modele.entite.Notification;
import com.edusmart.service.ServiceNotification;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class ControleurNotification {

    private final ServiceNotification serviceNotification;

    @GetMapping
    public ResponseEntity<List<Notification>> obtenirNotifications() {
        String uid = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(serviceNotification.obtenirNotifications(uid));
    }
}
