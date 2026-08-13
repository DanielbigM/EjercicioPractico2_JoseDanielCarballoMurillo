package com.medicare.app.serviceimpl;

import com.medicare.app.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void enviarCorreoBienvenida(String destinatario, String nombreUsuario) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(destinatario);
            mensaje.setSubject("¡Bienvenido a MediCare!");
            mensaje.setText("Hola " + nombreUsuario + ",\n\n"
                    + "Tu cuenta en la plataforma MediCare ha sido creada exitosamente.\n"
                    + "Ya puedes acceder a la gestión de citas y servicios médicos.\n\n"
                    + "Saludos cordiales,\nEquipo MediCare.");
            mailSender.send(mensaje);
        } catch (Exception ex) {
            System.err.println("Error al enviar correo: " + ex.getMessage());
        }
    }
}
