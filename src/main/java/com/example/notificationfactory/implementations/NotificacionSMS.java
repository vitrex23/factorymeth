package com.example.notificationfactory.implementations;

import com.example.notificationfactory.interfaces.Notificacion;

public class NotificacionSMS implements Notificacion {
    @Override
    public String enviar() {
        return "Enviando notificación por SMS";
    }
}