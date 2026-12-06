package com.permuta.rwfiles.repository;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import org.springframework.stereotype.Repository;

import com.permuta.rwfiles.exception.AlmacenamientoException;
import com.permuta.rwfiles.exception.DatosInvalidosException;
import com.permuta.rwfiles.exception.FicheroNoEncontradoException;
import com.permuta.rwfiles.model.PuntoInteres;

/**
 * PuntoInteresRepo
 */
@Repository 
public class PuntoInteresRepo {

    private static final String CSV = ".csv";

    public static final Path RUTA_DESTINO = Path.of("documentos");

    public static final String CABECERA_CSV = "id,nombre,categoria,valoracion\n";
    private List<PuntoInteres> pntsInMemory = new ArrayList<>();

    public Stream<String> leer(Path aPath) {

        if (!Files.exists(aPath)) {
            throw new FicheroNoEncontradoException(aPath);
        }

        try {
            return Files.lines(aPath);
        } catch (IOException e) {
            throw new AlmacenamientoException("Error al cargar el fichero", e);
        }
    }

    public int save(Stream<PuntoInteres> items) {
        var lista = items.toList();

        // Validamos todo antes de guardar nada, para que la carga sea atómica:
        // si hay un id repetido (ya guardado o repetido dentro del propio fichero), no se guarda ninguno
        Set<Integer> ids = new HashSet<>();
        pntsInMemory.forEach(p -> ids.add(p.id()));
        for (PuntoInteres p : lista) {
            if (!ids.add(p.id())) {
                throw new DatosInvalidosException("Ya existe un punto de interés con el id " + p.id());
            }
        }

        pntsInMemory.addAll(lista);

        return lista.size();
    }

    public Path volcar2Csv() {

        // 1. Calcular ruta de destino
        Path ruta = RUTA_DESTINO.resolve(Instant.now().toEpochMilli() + CSV);

        // 2. Crear directorios y fichero
        try {
            Files.createDirectories(ruta.getParent());
            Files.createFile(ruta);

            // 3. Crear la cabecera en string -> Se hizo una constante

            // 4. Convetir lineas a string
            // 4.1 como convierto un Punto de interes a un String separado por comas
            var lineasInteres = pntsInMemory.stream().map(
                    pi -> puntoInteres2LineaCsv(pi)).toList();

            // 5. Escribir la cabecera
            Files.writeString(ruta, CABECERA_CSV);
            //6. Escribir lineas
            Files.write(ruta, lineasInteres, StandardOpenOption.APPEND);
            
            return ruta;
        } catch (IOException e) {
            throw new AlmacenamientoException(
                    String.format("Problemas creando la ruta al fichero en %s", ruta.toString()), e);
        }

    }

    private String puntoInteres2LineaCsv(PuntoInteres pi) {
        return pi.id() + "," + pi.nombre() + "," + pi.categoria().toString() + "," + pi.valoracion();
    }

}
