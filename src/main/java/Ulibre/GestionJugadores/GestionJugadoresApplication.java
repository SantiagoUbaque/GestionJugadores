package Ulibre.GestionJugadores;

import Ulibre.GestionJugadores.servicio.ServicioJugador;
import Ulibre.GestionJugadores.gui.Ventana;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import javax.swing.*;

@SpringBootApplication
public class GestionJugadoresApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(GestionJugadoresApplication.class);
		app.setHeadless(false);

		ApplicationContext context = app.run(args);
		ServicioJugador servicio = context.getBean(ServicioJugador.class);

		SwingUtilities.invokeLater(() -> {
			new Ventana(servicio);
		});
	}
}