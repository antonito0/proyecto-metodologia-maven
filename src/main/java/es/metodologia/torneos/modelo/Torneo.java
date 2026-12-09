package es.metodologia.torneos.modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Torneo deportivo: conjunto de equipos y de partidos, con sus reglas de negocio.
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

    /**
     * Añade un equipo. No se permiten nombres vacíos ni repetidos (sin distinguir mayúsculas).
     */
    public void agregarEquipo(Equipo equipo) {
        if (equipo == null || equipo.getNombre() == null || equipo.getNombre().isBlank()) {
            throw new IllegalArgumentException("El equipo debe tener nombre");
        }
        for (Equipo existente : equipos) {
            if (existente.getNombre().equalsIgnoreCase(equipo.getNombre())) {
                throw new IllegalArgumentException("Ya existe el equipo " + equipo.getNombre());
            }
        }
        equipos.add(equipo);
    }

    /**
     * Genera el calendario todos contra todos (una vuelta). Los partidos se crean sin
     * resultado (goles a null) hasta que se registra con {@link #registrarResultado}.
     */
    public void generarCalendario() {
        if (equipos.size() < 2) {
            throw new IllegalStateException("Se necesitan al menos 2 equipos para generar el calendario");
        }
        partidos.clear();
        for (int i = 0; i < equipos.size(); i++) {
            for (int j = i + 1; j < equipos.size(); j++) {
                partidos.add(new Partido(equipos.get(i).getNombre(), equipos.get(j).getNombre()));
            }
        }
    }

    /**
     * Registra el resultado de un partido que ya existe en el calendario.
     */
    public void registrarResultado(String local, String visitante, int golesLocal, int golesVisitante) {
        if (golesLocal < 0 || golesVisitante < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }
        if (local != null && local.equals(visitante)) {
            throw new IllegalArgumentException("Un equipo no puede jugar contra sí mismo");
        }
        Partido partido = buscarPartido(local, visitante);
        if (partido.haSidoJugado()) {
            throw new IllegalArgumentException("El partido " + local + " - " + visitante + " ya tiene resultado");
        }
        partido.setGolesLocal(golesLocal);
        partido.setGolesVisitante(golesVisitante);
    }

    private Partido buscarPartido(String local, String visitante) {
        for (Partido p : partidos) {
            if (p.getLocal().equals(local) && p.getVisitante().equals(visitante)) {
                return p;
            }
        }
        throw new IllegalArgumentException("No existe el partido " + local + " - " + visitante);
    }

    /**
     * Calcula la clasificación con los partidos jugados (los pendientes no cuentan).
     * Orden: puntos, diferencia de goles, goles a favor y, por último, nombre.
     */
    public List<FilaClasificacion> obtenerClasificacion() {
        Map<String, FilaClasificacion> filas = new LinkedHashMap<>();
        for (Equipo equipo : equipos) {
            filas.put(equipo.getNombre(), new FilaClasificacion(equipo.getNombre()));
        }
        for (Partido p : partidos) {
            if (!p.haSidoJugado()) {
                continue;
            }
            filas.get(p.getLocal()).registrar(p.getGolesLocal(), p.getGolesVisitante());
            filas.get(p.getVisitante()).registrar(p.getGolesVisitante(), p.getGolesLocal());
        }
        List<FilaClasificacion> tabla = new ArrayList<>(filas.values());
        tabla.sort(Comparator
                .comparingInt(FilaClasificacion::getPuntos).reversed()
                .thenComparing(Comparator.comparingInt(FilaClasificacion::getDiferenciaGoles).reversed())
                .thenComparing(Comparator.comparingInt(FilaClasificacion::getGolesFavor).reversed())
                .thenComparing(FilaClasificacion::getEquipo));
        return tabla;
    }
}
