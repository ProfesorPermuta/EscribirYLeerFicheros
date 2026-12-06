package com.permuta.rwfiles.model;

/** Punto de interés de una ciudad (monumento, museo, parque...). */
public record PuntoInteres(int id, String nombre, TipoCategoria categoria, int valoracion) {
}
