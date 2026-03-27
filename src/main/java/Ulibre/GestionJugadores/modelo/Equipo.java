package Ulibre.GestionJugadores.modelo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "equipo")
@Data
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
}
