package com.permuta.rwfiles.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Body para dar de alta un punto de interés; el id lo asigna el repository. */
public record PuntoInteresRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        @Pattern(regexp = "[^,\\r\\n]*", message = "El nombre no puede contener comas ni saltos de línea")
        String nombre,

        @NotBlank(message = "La categoría es obligatoria")
        @Size(max = 50, message = "La categoría no puede superar los 50 caracteres")
        @Pattern(regexp = "[^,\\r\\n]*", message = "La categoría no puede contener comas ni saltos de línea")
        String categoria,

        @Min(value = 1, message = "La valoración debe estar entre 1 y 5")
        @Max(value = 5, message = "La valoración debe estar entre 1 y 5")
        int valoracion) {
}
