package com.permuta.rwfiles.dto.request;

import java.nio.file.Path;

import jakarta.validation.constraints.NotBlank;

/** Body con la ruta de un fichero del servidor, para cargar o exportar. */
public record RutaRequest(

        @NotBlank(message = "La ruta es obligatoria")
        String ruta) {

    public Path aPath() {
        return Path.of(ruta.trim());
    }
}
