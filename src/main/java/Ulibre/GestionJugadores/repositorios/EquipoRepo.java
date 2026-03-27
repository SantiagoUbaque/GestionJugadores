package Ulibre.GestionJugadores.repositorios;

import Ulibre.GestionJugadores.modelo.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EquipoRepo extends JpaRepository<Equipo, Integer> {
    Optional<Equipo> findByNombre(String nombre);
}
