package ar.edu.utn.ba.ddsi.climalert;

import static org.assertj.core.api.Assertions.assertThat;

import ar.edu.utn.ba.ddsi.climalert.config.ClimaCorreoProperties;
import ar.edu.utn.ba.ddsi.climalert.dto.Clima;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ClimalertApplicationTests {

	@Autowired
	private ConsultorDeClima consultorDeClima;
	@Autowired
	private NotificadorAlerta notificadorAlerta;
	@Autowired
	private ClimaCorreoProperties propiedades;

	@Test
	void contextLoads() {

	}

	@Test
	public void testConsultorDeClima() {
		Clima clima = consultorDeClima.obtenerClima();

		System.out.println(clima.getDatos().getTemperatura());
		System.out.println(clima.getDatos().getHumedad());

		assertThat(clima).isNotNull();
		assertThat(clima.getDatos().getTemperatura()).isGreaterThan(0);
		assertThat(clima.getDatos().getHumedad()).isBetween(0, 100);

	}

	@Test
	public void testEnviarCorreo() throws MessagingException {
		consultorDeClima.obtenerClima();
		consultorDeClima.obtenerClima();
		consultorDeClima.obtenerClima();

		notificadorAlerta.enviarCorreo(propiedades.getPrueba(), 40, 10);
		System.out.println("OK");

	}

}
