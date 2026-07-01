package ar.edu.utn.ba.ddsi.climalert.schedulers;

import ar.edu.utn.ba.ddsi.climalert.services.ClimaService;
import jakarta.mail.MessagingException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RequestWeatherApiScheduler {
  private final ClimaService climaService;

  public RequestWeatherApiScheduler(ClimaService climaService) {
    this.climaService = climaService;
  }

  @Scheduled(fixedRate = 300000)
  public void obtenerDatosClima(){
    climaService.obtenerDatosDelClima();
  }

  @Scheduled(fixedRate = 60000)
  public void procesarInfoDelClima() throws MessagingException {
    climaService.analizarInfoDelClima();
  }
}
