package es.metodologia.torneos;

import es.metodologia.torneos.modelo.Equipo;
import es.metodologia.torneos.modelo.FilaClasificacion;
import es.metodologia.torneos.modelo.Jugador;
import es.metodologia.torneos.modelo.Torneo;
import es.metodologia.torneos.persistencia.TorneoJson;
import java.nio.file.Path;

/**
 * Demostración automática: crea un torneo, genera el calendario, registra resultados,
 * muestra la clasificación y guarda/carga el torneo en JSON (Jackson).
 */
public class Main {

    public static void main(String[] args) throws Exception {
        Torneo torneo = new Torneo("Copa de Invierno");
        torneo.agregarEquipo(equipo("Leones", "Ana", 10, "Marta", 9));
        torneo.agregarEquipo(equipo("Halcones", "Luis", 7, "Pablo", 3));
        torneo.agregarEquipo(equipo("Tigres", "Sara", 8, "Diego", 5));
        torneo.agregarEquipo(equipo("Lobos", "Iker", 4, "Lucía", 11));

        torneo.generarCalendario();
        System.out.println("Calendario generado: " + torneo.getPartidos().size() + " partidos");

        // Se juegan 4 de los 6 partidos; los otros 2 quedan pendientes
        torneo.registrarResultado("Leones", "Halcones", 3, 1);
        torneo.registrarResultado("Leones", "Tigres", 2, 2);
        torneo.registrarResultado("Halcones", "Lobos", 0, 1);
        torneo.registrarResultado("Tigres", "Lobos", 2, 4);

        // Una validación en acción: un equipo contra sí mismo
        try {
            torneo.registrarResultado("Leones", "Leones", 1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }

        System.out.println("\nClasificación:");
        for (FilaClasificacion fila : torneo.obtenerClasificacion()) {
            System.out.println(fila);
        }

        // Guardar y volver a cargar con Jackson
        TorneoJson json = new TorneoJson();
        Path archivo = Path.of("torneo.json");
        json.guardar(torneo, archivo);
        Torneo cargado = json.cargar(archivo);
        System.out.println("\nTorneo guardado en " + archivo.toAbsolutePath());
        System.out.println("Cargado de nuevo: " + cargado.getNombre() + " con "
                + cargado.getEquipos().size() + " equipos y "
                + cargado.getPartidos().size() + " partidos");
    }

    private static Equipo equipo(String nombre, String jugador1, int dorsal1, String jugador2, int dorsal2) {
        Equipo equipo = new Equipo(nombre);
        equipo.agregarJugador(new Jugador(jugador1, dorsal1));
        equipo.agregarJugador(new Jugador(jugador2, dorsal2));
        return equipo;
    }
}
