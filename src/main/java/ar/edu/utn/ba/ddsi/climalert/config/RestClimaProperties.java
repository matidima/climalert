package ar.edu.utn.ba.ddsi.climalert.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "rest-clima")
@Data
public class RestClimaProperties {

  private String baseUrl;
  private String apiKey;
}
