package ar.edu.utn.ba.ddsi.climalert;

import ar.edu.utn.ba.ddsi.climalert.config.ClimaCorreoProperties;
import org.springframework.stereotype.Component;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

@Component
public class NotificadorAlerta {
  private final ClimaCorreoProperties propiedades;

  public NotificadorAlerta(ClimaCorreoProperties propiedades) {
    this.propiedades = propiedades;
  }

  public void enviarCorreos(Integer temperatura, Integer humedad) throws MessagingException {
    enviarCorreo(propiedades.getAdmin(), temperatura, humedad);
    enviarCorreo(propiedades.getEmergencias(), temperatura, humedad);
    enviarCorreo(propiedades.getMeteorologia(), temperatura, humedad);
  }

  public void enviarCorreo(String destino, Integer temperatura, Integer humedad) throws MessagingException {

    String usuario = propiedades.getEmisor();
    String contrasenia = propiedades.getContrasenia();
    String asunto = "Alerta de clima";
    String mensaje = "Se registraron los siguientes datos del clima:\n" +
        "Temperatura: " + temperatura + "°\n" +
        "Humedad: " + humedad + "%";

    Properties props = new Properties();
    props.put("mail.smtp.host", "smtp.gmail.com");
    props.put("mail.smtp.port", "587");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.starttls.enable", "true");

    Session session = Session.getInstance(props, new Authenticator() {
      @Override
      protected PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication(usuario, contrasenia);
      }
    });

    Message email = new MimeMessage(session);
    email.setFrom(new InternetAddress(usuario));
    email.setRecipients(Message.RecipientType.TO,
        InternetAddress.parse(destino));
    email.setSubject(asunto);
    email.setText(mensaje);

    Transport.send(email);
  }
}