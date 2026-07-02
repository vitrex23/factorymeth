package com.example.notificationfactory.service;

import com.example.notificationfactory.factory.NotificationFactory;
import com.example.notificationfactory.interfaces.Notificacion;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public String enviarNotificacion(String tipo) {
        Notificacion notificacion = NotificationFactory.crearNotificacion(tipo);
        if (notificacion == null) {
            return "Tipo de notificación no soportado";
        }
        return notificacion.enviar();
    }
}