package Ulibre.GestionJugadores.modelo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "jugadores")
@Data
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String identificacion;
    private Integer edad;

    @Enumerated(EnumType.STRING)
    private Posicion posicion;

    private Integer numero;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;
}
