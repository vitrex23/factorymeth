package com.example.notificationfactory.factory;

import com.example.notificationfactory.implementations.NotificacionEmail;
import com.example.notificationfactory.implementations.NotificacionSMS;
import com.example.notificationfactory.implementations.NotificacionWhatsApp;
import com.example.notificationfactory.interfaces.Notificacion;

public class NotificationFactory {

    public static Notificacion crearNotificacion(String tipo) {
        if (tipo == null) {
            return null;
        }
        switch (tipo.toLowerCase()) {
            case "email":
                return new NotificacionEmail();
            case "sms":
                return new NotificacionSMS();
            case "whatsapp":
                return new NotificacionWhatsApp();
            default:
                return null;
        }
    }
}