package es.metodologia.torneos.modelo;

/**
 * Partido entre dos equipos. Los goles son null hasta que se registra el resultado.
 */
public class Partido {

    private String local;
    private String visitante;
    private Integer golesLocal;
    private Integer golesVisitante;

    public Partido() {
    }

    public Partido(String local, String visitante) {
        this.local = local;
        this.visitante = visitante;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getVisitante() {
        return visitante;
    }

    public void setVisitante(String visitante) {
        this.visitante = visitante;
    }

    public Integer getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(Integer golesLocal) {
        this.golesLocal = golesLocal;
    }

    public Integer getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(Integer golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    /** Un partido está jugado cuando tiene los goles de los dos equipos. */
    public boolean haSidoJugado() {
        return golesLocal != null && golesVisitante != null;
    }
}
