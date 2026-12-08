package es.metodologia.torneos.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Torneo deportivo: conjunto de equipos y de partidos.
 * TODO (compañero): generación de calendario, registro de resultados, clasificación y validaciones.
 */
public class Torneo {

    private String nombre;
    private List<Equipo> equipos = new ArrayList<>();
    private List<Partido> partidos = new ArrayList<>();

    public Torneo() {
    }

    public Torneo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(List<Equipo> equipos) {
        this.equipos = equipos;
    }

    public List<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(List<Partido> partidos) {
        this.partidos = partidos;
    }

    public void agregarEquipo(Equipo equipo) {
        equipos.add(equipo);
    }
}
