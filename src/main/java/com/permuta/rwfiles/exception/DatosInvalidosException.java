package com.permuta.rwfiles.exception;

/** Los datos recibidos (CSV, body o ruta) no son válidos. Se traduce en un 400. */
public class DatosInvalidosException extends RuntimeException {

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
