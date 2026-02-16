package com.edusmart.service;

import com.edusmart.modele.entite.Notification;
import java.util.List;

public interface ServiceNotification {
    List<Notification> obtenirNotifications(String uidFirebase);
}
