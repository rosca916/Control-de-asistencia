package com.example.alcaldia.proyecto.AdminTime.Email;


import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import java.util.Properties;


public class ServiceEmail {



    public void EnvioEmail(Usuarios us) throws Exception {



        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        final String myEmail = "og400589@gmail.com";
        final String password ="jvec muid euds chsc";

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(myEmail, password);
            }
        });
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(myEmail));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(us.getCorreoElectronico()));
            message.setSubject("Alcaldia municipal de La Union Valle del Cauca");

            Multipart mul = new MimeMultipart();

            MimeBodyPart text = new MimeBodyPart();
            text.setText("Hola Señor/Señora "+ us.getNombreCompleto() + " Su usuario a sido creo para llevar el control"
            + " de la asistencia muchas gracias.\n"+ "Cada vez que pases a hacer tu registro se te enviara una notificacion "
            + "de comprovacion a la hora que ingresaste. Gracias por tu atencion.");


            mul.addBodyPart(text);


            message.setContent(mul);

            Transport.send(message);
            System.out.println("Correo enviado con éxito");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
