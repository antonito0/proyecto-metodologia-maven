package es.metodologia.torneos.modelo;

/**
 * Una fila de la tabla de clasificación: estadísticas de un equipo.
 */
public class FilaClasificacion {

    private final String equipo;
    private int jugados;
    private int ganados;
    private int empatados;
    private int perdidos;
    private int golesFavor;
    private int golesContra;

    public FilaClasificacion(String equipo) {
        this.equipo = equipo;
    }

    /** Suma el resultado de un partido jugado desde el punto de vista de este equipo. */
    void registrar(int golesPropios, int golesRivales) {
        jugados++;
        golesFavor += golesPropios;
        golesContra += golesRivales;
        if (golesPropios > golesRivales) {
            ganados++;
        } else if (golesPropios == golesRivales) {
            empatados++;
        } else {
            perdidos++;
        }
    }

    public String getEquipo() {
        return equipo;
    }

    public int getJugados() {
        return jugados;
    }

    public int getGanados() {
        return ganados;
    }

    public int getEmpatados() {
        return empatados;
    }

    public int getPerdidos() {
        return perdidos;
    }

    public int getGolesFavor() {
        return golesFavor;
    }

    public int getGolesContra() {
        return golesContra;
    }

    public int getDiferenciaGoles() {
        return golesFavor - golesContra;
    }

    /** 3 puntos por victoria, 1 por empate, 0 por derrota. */
    public int getPuntos() {
        return ganados * 3 + empatados;
    }

    @Override
    public String toString() {
        return String.format("%-10s PJ:%d G:%d E:%d P:%d GF:%d GC:%d DG:%+d PTS:%d",
                equipo, jugados, ganados, empatados, perdidos,
                golesFavor, golesContra, getDiferenciaGoles(), getPuntos());
    }
}
