package com.example.alcaldia.proyecto.AdminTime.Email;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioUsuario.RepositoryUsuariompl;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.Properties;

@Service
public class EnvioIngreso {
    @Autowired
    private RepositoryUsuariompl usr;
    public void EnvioEmail(Asistencia asis) throws Exception {

        Optional<Usuarios> user = usr.findByid(asis.getUser());
        Usuarios Us = user.get();


        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
        String time = asis.getFecha_hora().toLocalTime().format(formato);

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
                    InternetAddress.parse(Us.getCorreoElectronico()));
            message.setSubject("Alcaldia municipal de La Union Valle del Cauca");

            Multipart mul = new MimeMultipart();

            MimeBodyPart text = new MimeBodyPart();
            text.setText("Hola Señor/Señora "+ Us.getNombreCompleto() + ". Su ingreso a la dependencia fue a las "
            + time + ". Gracias por tu ayuda para llevar un mejor control de tu horario.");


            mul.addBodyPart(text);


            message.setContent(mul);

            Transport.send(message);
            System.out.println("Correo enviado con éxito");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
