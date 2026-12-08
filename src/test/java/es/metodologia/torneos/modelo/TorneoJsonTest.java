package es.metodologia.torneos.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

class TorneoJsonTest {

    @Test
    void torneoSeConvierteAJsonYVuelve() throws Exception {
        Torneo torneo = new Torneo("Copa de Invierno");
        Equipo leones = new Equipo("Leones");
        leones.agregarJugador(new Jugador("Ana", 10));
        torneo.agregarEquipo(leones);

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(torneo);
        Torneo leido = mapper.readValue(json, Torneo.class);

        assertEquals("Copa de Invierno", leido.getNombre());
        assertEquals(1, leido.getEquipos().size());
        assertEquals("Ana", leido.getEquipos().get(0).getJugadores().get(0).getNombre());
    }
}
