package com.permuta.rwfiles.service;

import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.stereotype.Service;

import com.permuta.rwfiles.exception.AlmacenamientoException;
import com.permuta.rwfiles.exception.DatosInvalidosException;
import com.permuta.rwfiles.model.PuntoInteres;
import com.permuta.rwfiles.model.TipoCategoria;
import com.permuta.rwfiles.repository.PuntoInteresRepo;

@Service
/**
 * PuntoInteresService
 */
public class PuntoInteresService {

    private static final String CHAR_SPLIT_CSV = ",";
    private PuntoInteresRepo repo;

    public int cargar(Path aPath) {

        // leer el fichero de memoria y obtenerlo en formato de String
        // try-with-resources: el Stream de Files.lines se cierra siempre,
        // incluso si linea2Model lanza una excepción
        try (var cadenaCsvStream = repo.leer(aPath)) {
            var items = cadenaCsvStream
                    .skip(1)
                    .map(linea -> linea2Model(linea));
            return repo.save(items);
        } catch (UncheckedIOException e) {
            // Files.lines lee de forma perezosa: los errores de E/S aparecen al consumir el stream
            throw new AlmacenamientoException("Error al leer el fichero", e.getCause());
        }
    }

    private PuntoInteres linea2Model(String linea) {
        //1. Separo la linea por , (split) -> List<String>
        var datos = linea.split(CHAR_SPLIT_CSV);
        //2. para cada dato, convertirlo a cada atributo del modelo -> batiburrillo de datos
        int id = 0;
        try{
            id = Integer.parseInt(datos[0].trim());
        }catch(NumberFormatException e){
            throw new DatosInvalidosException("El formato del id no es correcto");
        }

        String nombre = datos[1].trim();
        TipoCategoria cat = TipoCategoria.desdeTexto(datos[2]);

        int val = 0;
        try{
            val = Integer.parseInt(datos[3].trim());
        }catch(NumberFormatException e){
            throw new DatosInvalidosException("El formato de la valoración no es correcto");
        }
        //3. Creamos un modelo con los datos del batiburrillo
        return new PuntoInteres(id, nombre, cat, val);
    }

}
