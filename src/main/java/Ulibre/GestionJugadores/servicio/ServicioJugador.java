package Ulibre.GestionJugadores.servicio;

import Ulibre.GestionJugadores.modelo.Equipo;
import Ulibre.GestionJugadores.modelo.Jugador;
import Ulibre.GestionJugadores.repositorios.EquipoRepo;
import Ulibre.GestionJugadores.repositorios.JugadorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioJugador {
    @Autowired
    private EquipoRepo equipoRepo;

    @Autowired
    private JugadorRepo jugadorRepo;

    public Jugador guardar(Jugador jugador) {

        Equipo equipo = equipoRepo.findByNombre(jugador.getEquipo().getNombre())
                .orElseGet(() -> equipoRepo.save(jugador.getEquipo()));

        jugador.setEquipo(equipo);

        return jugadorRepo.save(jugador);
    }
}
