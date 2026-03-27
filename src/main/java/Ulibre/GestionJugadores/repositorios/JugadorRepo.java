package Ulibre.GestionJugadores.repositorios;

import Ulibre.GestionJugadores.modelo.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JugadorRepo extends JpaRepository<Jugador, Integer> {
}
