package es.metodologia.torneos.modelo;

/**
 * Jugador de un equipo. POJO con constructor vacío y getters/setters
 * para que Jackson pueda serializarlo/deserializarlo.
 */
public class Jugador {

    private String nombre;
    private int dorsal;

    public Jugador() {
    }

    public Jugador(String nombre, int dorsal) {
        this.nombre = nombre;
        this.dorsal = dorsal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }
}
