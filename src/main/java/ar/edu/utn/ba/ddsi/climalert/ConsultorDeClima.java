package ar.edu.utn.ba.ddsi.climalert;

import ar.edu.utn.ba.ddsi.climalert.config.RestClimaProperties;
import ar.edu.utn.ba.ddsi.climalert.dto.Clima;
import java.net.URI;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class ConsultorDeClima {
  private final RestTemplate restTemplate;
  private final RestClimaProperties propiedades;

  public ConsultorDeClima(RestTemplate restTemplate, RestClimaProperties propiedades) {
    this.restTemplate = restTemplate;
    this.propiedades = propiedades;
  }

  public Clima obtenerClima() {
    URI uri =
        UriComponentsBuilder.fromUriString(propiedades.getBaseUrl())
            .path("/current.json")
            .queryParam("key", propiedades.getApiKey())
            .queryParam("q", "Buenos Aires")
            .queryParam("current_fields", "temp_c,humidity")
            .build()
            .toUri();

    return restTemplate.getForObject(uri, Clima.class);
  }

}

