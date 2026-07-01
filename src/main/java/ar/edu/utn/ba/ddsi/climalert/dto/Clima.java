package ar.edu.utn.ba.ddsi.climalert.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class Clima {

  @JsonProperty("current")
  private Informacion datos;


}
