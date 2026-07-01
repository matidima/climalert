package ar.edu.utn.ba.ddsi.climalert.services;

import ar.edu.utn.ba.ddsi.climalert.ConsultorDeClima;
import ar.edu.utn.ba.ddsi.climalert.NotificadorAlerta;
import ar.edu.utn.ba.ddsi.climalert.dto.Clima;
import ar.edu.utn.ba.ddsi.climalert.repositories.ClimasRepository;
import jakarta.mail.MessagingException;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ClimaService {
  public final ClimasRepository climasRepository;
  public final ConsultorDeClima consultorDeClima;
  public final NotificadorAlerta notificadorAlerta;

  public ClimaService(ClimasRepository climasRepository, ConsultorDeClima consultorDeClima, NotificadorAlerta notificadorAlerta) {
    this.climasRepository = climasRepository;
    this.consultorDeClima = consultorDeClima;
    this.notificadorAlerta = notificadorAlerta;
  }

  public void obtenerDatosDelClima(){
    Clima clima = consultorDeClima.obtenerClima();
    climasRepository.create(clima);
  }

  public void analizarInfoDelClima() throws MessagingException {
    Optional<Clima> ultimoDatoDelClima = climasRepository.getLast();
    Integer temperatura = ultimoDatoDelClima.get().getDatos().getTemperatura();
    Integer humedad = ultimoDatoDelClima.get().getDatos().getHumedad();
    if(verificarAlerta(temperatura, humedad)){
      notificadorAlerta.enviarCorreos(temperatura, humedad);
    }
  }

  public boolean verificarAlerta(Integer temperatura, Integer humedad) {
    return esMayorTemperatura(temperatura) || esMayorHumedad(humedad);
  }

  public boolean esMayorHumedad(Integer humedad){
    return humedad >= 60;
  }

  public boolean esMayorTemperatura(Integer temperatura){
    return temperatura >= 35;
  }
}
