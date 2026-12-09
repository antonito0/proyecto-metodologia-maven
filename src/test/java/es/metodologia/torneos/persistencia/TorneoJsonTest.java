package es.metodologia.torneos.persistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import es.metodologia.torneos.modelo.Equipo;
import es.metodologia.torneos.modelo.Jugador;
import es.metodologia.torneos.modelo.Partido;
import es.metodologia.torneos.modelo.Torneo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TorneoJsonTest {

    @TempDir
    Path carpetaTemporal;

    private final TorneoJson repositorio = new TorneoJson();

    private Torneo torneoDeEjemplo() {
        Equipo leones = new Equipo("Leones");
        leones.agregarJugador(new Jugador("Ana", 10));
        Equipo halcones = new Equipo("Halcones");
        halcones.agregarJugador(new Jugador("Luis", 7));

        Torneo torneo = new Torneo("Copa de Invierno");
        torneo.agregarEquipo(leones);
        torneo.agregarEquipo(halcones);

        Partido jugado = new Partido("Leones", "Halcones");
        jugado.setGolesLocal(2);
        jugado.setGolesVisitante(1);
        torneo.getPartidos().add(jugado);
        torneo.getPartidos().add(new Partido("Halcones", "Leones"));
        return torneo;
    }

    @Test
    void guardarYCargarDevuelveElMismoTorneo() throws IOException {
        Path archivo = carpetaTemporal.resolve("torneo.json");

        repositorio.guardar(torneoDeEjemplo(), archivo);
        Torneo cargado = repositorio.cargar(archivo);

        assertEquals("Copa de Invierno", cargado.getNombre());
        assertEquals(2, cargado.getEquipos().size());
        assertEquals("Leones", cargado.getEquipos().get(0).getNombre());
        assertEquals("Ana", cargado.getEquipos().get(0).getJugadores().get(0).getNombre());
        assertEquals(10, cargado.getEquipos().get(0).getJugadores().get(0).getDorsal());
        assertEquals(2, cargado.getPartidos().size());
        assertEquals(2, cargado.getPartidos().get(0).getGolesLocal());
        assertEquals(1, cargado.getPartidos().get(0).getGolesVisitante());
        assertNull(cargado.getPartidos().get(1).getGolesLocal());
    }

    @Test
    void guardarCreaUnArchivoConContenidoJson() throws IOException {
        Path archivo = carpetaTemporal.resolve("torneo.json");

        repositorio.guardar(torneoDeEjemplo(), archivo);

        assertTrue(Files.exists(archivo));
        String contenido = Files.readString(archivo);
        assertTrue(contenido.contains("\"nombre\""));
        assertTrue(contenido.contains("Copa de Invierno"));
    }

    @Test
    void guardarCreaLasCarpetasQueFaltan() throws IOException {
        Path archivo = carpetaTemporal.resolve("datos").resolve("2026").resolve("torneo.json");

        repositorio.guardar(torneoDeEjemplo(), archivo);

        assertTrue(Files.exists(archivo));
    }

    @Test
    void cargarUnArchivoQueNoExisteLanzaExcepcion() {
        Path inexistente = carpetaTemporal.resolve("no-existe.json");

        assertThrows(FileNotFoundException.class, () -> repositorio.cargar(inexistente));
    }

    @Test
    void cargarUnJsonInvalidoLanzaExcepcion() throws IOException {
        Path archivo = carpetaTemporal.resolve("roto.json");
        Files.writeString(archivo, "esto no es json");

        assertThrows(IOException.class, () -> repositorio.cargar(archivo));
    }

    @Test
    void guardarUnTorneoNuloLanzaExcepcion() {
        Path archivo = carpetaTemporal.resolve("torneo.json");

        assertThrows(NullPointerException.class, () -> repositorio.guardar(null, archivo));
    }
}
