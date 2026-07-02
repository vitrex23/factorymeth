package com.example.notificationfactory.controller;

import com.example.notificationfactory.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notificaciones")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/email")
    public String enviarEmail() {
        return notificationService.enviarNotificacion("email");
    }

    @GetMapping("/sms")
    public String enviarSMS() {
        return notificationService.enviarNotificacion("sms");
    }

    @GetMapping("/whatsapp")
    public String enviarWhatsApp() {
        return notificationService.enviarNotificacion("whatsapp");
    }

    // Alternative endpoint with parameter
    @GetMapping("/{tipo}")
    public String enviarNotificacion(@PathVariable String tipo) {
        return notificationService.enviarNotificacion(tipo);
    }
}