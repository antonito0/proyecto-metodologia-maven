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

        Torneo torneo = new Torneo("Copa de Invierno");
        torneo.agregarEquipo(leones);
        torneo.agregarEquipo(halcones);
        torneo.getPartidos().add(new Partido("Leones", "Halcones"));

        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        System.out.println(mapper.writeValueAsString(torneo));
    }
}
