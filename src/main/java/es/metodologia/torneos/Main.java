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
        Equipo leones = new Equipo("Leones");
        leones.agregarJugador(new Jugador("Ana", 10));
        Equipo halcones = new Equipo("Halcones");
        halcones.agregarJugador(new Jugador("Luis", 7));
        Equipo tigres = new Equipo("Tigres");
        leones.agregarJugador(new Jugador("Marta", 9));
        Equipo lobos = new Equipo("Lobos");
        halcones.agregarJugador(new Jugador("Iker", 4));

        Torneo torneo = new Torneo("Copa de Invierno");
        generarCalendario(leones, halcones, tigres, lobos, torneo);
        registrarResultado ("Leones", "Halcones", 3, 1, torneo);
        registrarResultado ("Tigres", "Lobos", 2, 4, torneo);

        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        System.out.println(mapper.writeValueAsString(torneo));
    }

    private static void generarCalendario(Equipo leones,Equipo halcones, Equipo tigres,Equipo lobos, Torneo torneo) {
        torneo.agregarEquipo(leones);
        torneo.agregarEquipo(halcones);
        torneo.agregarEquipo(tigres);
        torneo.agregarEquipo(lobos);
        torneo.getPartidos().add(new Partido("Leones", "Halcones"));
        torneo.getPartidos().add(new Partido("Leones", "Tigres"));
        torneo.getPartidos().add(new Partido("Leones", "Lobos"));
        torneo.getPartidos().add(new Partido("Halcones", "Tigres"));
        torneo.getPartidos().add(new Partido("Halcones", "Lobos"));
        torneo.getPartidos().add(new Partido("Tigres", "Lobos"));
    }

    private static void registrarResultado (String local, String visitante, int golesLocal, int golesVisitante, Torneo torneo) {
        for (Partido p : torneo.getPartidos()) {
            if (p.getLocal().equals(local) && p.getVisitante().equals(visitante)) {
                p.setGolesLocal(golesLocal);
                p.setGolesVisitante(golesVisitante);
            }
        }
    }
}
