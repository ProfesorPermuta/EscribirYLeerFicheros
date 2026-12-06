package com.permuta.rwfiles.exception;

/** Fallo inesperado al leer o escribir en el almacenamiento. Se traduce en un 500. */
public class AlmacenamientoException extends RuntimeException {

    public AlmacenamientoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
