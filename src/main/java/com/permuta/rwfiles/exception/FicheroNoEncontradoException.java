package com.permuta.rwfiles.exception;

import java.nio.file.Path;

/** El fichero (o la carpeta de destino) indicado no existe. Se traduce en un 404. */
public class FicheroNoEncontradoException extends RuntimeException {

    public FicheroNoEncontradoException(Path ruta) {
        super("No existe el fichero o la carpeta: " + ruta);
    }
}
