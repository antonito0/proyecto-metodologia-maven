package es.metodologia.torneos.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Equipo participante en un torneo.
 */
public class Equipo {

    private String nombre;
    private List<Jugador> jugadores = new ArrayList<>();

    public Equipo() {
    }

    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
    }
}
