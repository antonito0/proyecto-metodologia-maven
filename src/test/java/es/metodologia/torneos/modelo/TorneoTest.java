package es.metodologia.torneos.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TorneoTest {

    private Torneo torneoCon(String... nombres) {
        Torneo torneo = new Torneo("Copa de prueba");
        for (String nombre : nombres) {
            torneo.agregarEquipo(new Equipo(nombre));
        }
        return torneo;
    }

    // ---------- equipos ----------

    @Test
    void agregarEquipoDuplicadoLanzaExcepcion() {
        Torneo torneo = torneoCon("Leones");

        assertThrows(IllegalArgumentException.class, () -> torneo.agregarEquipo(new Equipo("leones")));
    }

    @Test
    void agregarEquipoSinNombreLanzaExcepcion() {
        Torneo torneo = new Torneo("Copa");

        assertThrows(IllegalArgumentException.class, () -> torneo.agregarEquipo(new Equipo("  ")));
    }

    // ---------- calendario ----------

    @Test
    void calendarioDeCuatroEquiposTieneSeisPartidosSinResultado() {
        Torneo torneo = torneoCon("A", "B", "C", "D");

        torneo.generarCalendario();

        assertEquals(6, torneo.getPartidos().size());
        for (Partido p : torneo.getPartidos()) {
            assertFalse(p.haSidoJugado());
            assertNull(p.getGolesLocal());
        }
    }

    @Test
    void calendarioNoRepiteEmparejamientos() {
        Torneo torneo = torneoCon("A", "B", "C", "D");

        torneo.generarCalendario();

        Set<String> vistos = new HashSet<>();
        for (Partido p : torneo.getPartidos()) {
            assertTrue(vistos.add(p.getLocal() + "-" + p.getVisitante()));
        }
    }

    @Test
    void calendarioConUnSoloEquipoLanzaExcepcion() {
        Torneo torneo = torneoCon("A");

        assertThrows(IllegalStateException.class, torneo::generarCalendario);
    }

    // ---------- resultados ----------

    @Test
    void registrarResultadoGuardaLosGoles() {
        Torneo torneo = torneoCon("A", "B");
        torneo.generarCalendario();

        torneo.registrarResultado("A", "B", 3, 1);

        Partido p = torneo.getPartidos().get(0);
        assertTrue(p.haSidoJugado());
        assertEquals(3, p.getGolesLocal());
        assertEquals(1, p.getGolesVisitante());
    }

    @Test
    void golesNegativosLanzanExcepcion() {
        Torneo torneo = torneoCon("A", "B");
        torneo.generarCalendario();

        assertThrows(IllegalArgumentException.class, () -> torneo.registrarResultado("A", "B", -1, 2));
    }

    @Test
    void unEquipoContraSiMismoLanzaExcepcion() {
        Torneo torneo = torneoCon("A", "B");
        torneo.generarCalendario();

        assertThrows(IllegalArgumentException.class, () -> torneo.registrarResultado("A", "A", 1, 0));
    }

    @Test
    void partidoInexistenteLanzaExcepcion() {
        Torneo torneo = torneoCon("A", "B");
        torneo.generarCalendario();

        assertThrows(IllegalArgumentException.class, () -> torneo.registrarResultado("A", "Z", 1, 0));
    }

    @Test
    void registrarDosVecesElMismoPartidoLanzaExcepcion() {
        Torneo torneo = torneoCon("A", "B");
        torneo.generarCalendario();
        torneo.registrarResultado("A", "B", 1, 0);

        assertThrows(IllegalArgumentException.class, () -> torneo.registrarResultado("A", "B", 2, 2));
    }

    // ---------- clasificación ----------

    @Test
    void victoriaDa3PuntosEmpateDa1YDerrotaDa0() {
        Torneo torneo = torneoCon("A", "B", "C");
        torneo.generarCalendario(); // A-B, A-C, B-C
        torneo.registrarResultado("A", "B", 2, 0); // gana A
        torneo.registrarResultado("A", "C", 1, 1); // empate
        torneo.registrarResultado("B", "C", 0, 3); // gana C

        List<FilaClasificacion> tabla = torneo.obtenerClasificacion();

        assertEquals("C", tabla.get(0).getEquipo());
        assertEquals(4, tabla.get(0).getPuntos());
        assertEquals("A", tabla.get(1).getEquipo());
        assertEquals(4, tabla.get(1).getPuntos());
        assertEquals("B", tabla.get(2).getEquipo());
        assertEquals(0, tabla.get(2).getPuntos());
    }

    @Test
    void losPartidosPendientesNoCuentanEnLaClasificacion() {
        Torneo torneo = torneoCon("A", "B", "C");
        torneo.generarCalendario();
        torneo.registrarResultado("A", "B", 1, 0);

        List<FilaClasificacion> tabla = torneo.obtenerClasificacion();

        int totalJugados = 0;
        for (FilaClasificacion fila : tabla) {
            totalJugados += fila.getJugados();
        }
        assertEquals(2, totalJugados); // un partido cuenta para los dos equipos
        assertEquals("A", tabla.get(0).getEquipo());
        assertEquals(3, tabla.get(0).getPuntos());
    }

    @Test
    void conIgualdadDePuntosDesempataLaDiferenciaDeGoles() {
        Torneo torneo = torneoCon("A", "B", "C", "D");
        torneo.generarCalendario();
        torneo.registrarResultado("A", "B", 5, 0); // A: 3 pts, DG +5
        torneo.registrarResultado("C", "D", 1, 0); // C: 3 pts, DG +1

        List<FilaClasificacion> tabla = torneo.obtenerClasificacion();

        assertEquals("A", tabla.get(0).getEquipo());
        assertEquals("C", tabla.get(1).getEquipo());
    }

    @Test
    void sinPartidosJugadosTodosTienenCeroPuntos() {
        Torneo torneo = torneoCon("A", "B");
        torneo.generarCalendario();

        for (FilaClasificacion fila : torneo.obtenerClasificacion()) {
            assertEquals(0, fila.getPuntos());
            assertEquals(0, fila.getJugados());
        }
    }
}
