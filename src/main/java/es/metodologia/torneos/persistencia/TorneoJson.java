package es.metodologia.torneos.persistencia;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import es.metodologia.torneos.modelo.Torneo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/**
 * Guarda y carga un {@link Torneo} en un archivo JSON usando Jackson.
 */
public class TorneoJson {

    private final ObjectMapper mapper;

    public TorneoJson() {
        this.mapper = new ObjectMapper()
                // JSON con sangrías, más fácil de leer
                .enable(SerializationFeature.INDENT_OUTPUT)
                // Si el JSON trae campos que la clase no conoce, no falla
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
    }

    /**
     * Escribe el torneo en el archivo indicado. Crea las carpetas que falten
     * y sobrescribe el archivo si ya existe.
     */
    public void guardar(Torneo torneo, Path archivo) throws IOException {
        Objects.requireNonNull(torneo, "El torneo no puede ser nulo");
        Objects.requireNonNull(archivo, "El archivo no puede ser nulo");

        Path carpeta = archivo.toAbsolutePath().getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
        mapper.writeValue(archivo.toFile(), torneo);
    }

    /**
     * Lee un torneo desde el archivo JSON indicado.
     *
     * @throws FileNotFoundException si el archivo no existe
     * @throws IOException si el contenido no es un JSON válido de torneo
     */
    public Torneo cargar(Path archivo) throws IOException {
        Objects.requireNonNull(archivo, "El archivo no puede ser nulo");

        if (!Files.isRegularFile(archivo)) {
            throw new FileNotFoundException("No existe el archivo del torneo: " + archivo);
        }
        return mapper.readValue(archivo.toFile(), Torneo.class);
    }
}
