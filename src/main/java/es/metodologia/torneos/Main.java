package es.metodologia.torneos;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import es.metodologia.torneos.modelo.Equipo;
import es.metodologia.torneos.modelo.Jugador;
import es.metodologia.torneos.modelo.Partido;
import es.metodologia.torneos.modelo.Torneo;

/**
 * Punto de entrada. De momento demuestra que la dependencia Jackson está empaquetada
 * en el fat jar convirtiendo un torneo de ejemplo a JSON.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        Torneo torneo = new Torneo("Copa de Invierno");

        crearEquipo("Leones", "Ana", 10, torneo);
        crearEquipo("Halcones", "Luis", 7, torneo);
        crearEquipo("Tigres", "Marta", 9, torneo);
        crearEquipo("Lobos", "Iker", 4, torneo);

        generarCalendario("Leones", "Halcones", torneo);
        generarCalendario("Leones", "Tigres", torneo);
        generarCalendario("Leones", "Lobos", torneo);
        generarCalendario("Halcones", "Tigres", torneo);
        generarCalendario("Halcones", "Lobos", torneo);
        generarCalendario("Tigres", "Lobos", torneo);
        
        registrarResultado ("Leones", "Halcones", 3, 1, torneo);
        registrarResultado ("Tigres", "Lobos", 2, 4, torneo);

        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        System.out.println(mapper.writeValueAsString(torneo));
    }

    private static void crearEquipo(String nomE, String nomJ, int dorsal, Torneo t) {
        Equipo e = new Equipo(nomE);
        e.agregarJugador(new Jugador(nomJ, dorsal));
        for (Equipo eq : t.getEquipos()) {
            if (eq.getNombre().equals(e.getNombre())) {
                throw new IllegalArgumentException("No pueden existir dos equipos con el mismo nombre.");
            }
            t.agregarEquipo(e);
        }
    }

    private static void generarCalendario(String local, String visitante, Torneo torneo) {
        if (!local.equals(visitante)) {
            torneo.getPartidos().add(new Partido(local, visitante));
        } else {
            throw new IllegalArgumentException("Un equipo no puede jugar contra sí mismo.");
        }    
    }

    private static void registrarResultado (String local, String visitante, int golesLocal, int golesVisitante, Torneo torneo) {
        for (Partido p : torneo.getPartidos()) {
            if (golesLocal < 0 || golesVisitante < 0) {
                 throw new IllegalArgumentException("Los goles no pueden ser negativos.");
            } else if (p.getLocal().equals(local) && p.getVisitante().equals(visitante)) {
                if (p.getGolesLocal() != null || p.getGolesVisitante() != null) {
                    throw new IllegalArgumentException("Este partido ya se ha jugado");
                }
                p.setGolesLocal(golesLocal);
                p.setGolesVisitante(golesVisitante);
            }
        }
    }
}
