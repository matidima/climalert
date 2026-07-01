package ar.edu.utn.ba.ddsi.climalert.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Informacion {

  @JsonProperty("temp_c")
  private Integer temperatura;

  @JsonProperty("humidity")
  private Integer humedad;
}
