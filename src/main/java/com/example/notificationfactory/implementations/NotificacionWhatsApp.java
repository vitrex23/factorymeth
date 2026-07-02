package com.example.notificationfactory.implementations;

import com.example.notificationfactory.interfaces.Notificacion;

public class NotificacionWhatsApp implements Notificacion {
    @Override
    public String enviar() {
        return "Enviando notificación por WhatsApp";
    }
}