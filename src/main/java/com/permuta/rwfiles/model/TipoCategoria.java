package com.permuta.rwfiles.model;

import com.permuta.rwfiles.exception.DatosInvalidosException;

/**
 * TipoCategoria
 */
public enum TipoCategoria {
    FUENTE, EDIFICIO, PLAZA;

    /** Convierte un texto en categoría, sin distinguir mayúsculas ni espacios sobrantes. */
    public static TipoCategoria desdeTexto(String texto) {
        if (texto != null) {
            String limpio = texto.trim();
            for (TipoCategoria t : values()) {
                if (t.name().equalsIgnoreCase(limpio)) {
                    return t;
                }
            }
        }
        throw new DatosInvalidosException("La categoria indicada no existe");
    }
}
