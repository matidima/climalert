package ar.edu.utn.ba.ddsi.climalert.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "correo-clima")
@Data
public class ClimaCorreoProperties {

  private String emisor;
  private String contrasenia;
  private String prueba;
  private String admin;
  private String emergencias;
  private String meteorologia;
}