package com.permuta.rwfiles.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.permuta.rwfiles.dto.request.PuntoInteresRequest;
import com.permuta.rwfiles.dto.request.RutaRequest;
import com.permuta.rwfiles.dto.response.CargaResponse;
import com.permuta.rwfiles.dto.response.ExportacionResponse;
import com.permuta.rwfiles.dto.response.PuntoInteresResponse;
import com.permuta.rwfiles.mapper.PuntoInteresMapper;
import com.permuta.rwfiles.service.PuntoInteresService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/puntos-interes")
public class FileProcesorController {

    private final PuntoInteresService puntoInteresService;
    private final PuntoInteresMapper puntoInteresMapper;

    public FileProcesorController(PuntoInteresService puntoInteresService, PuntoInteresMapper puntoInteresMapper) {
        this.puntoInteresService = puntoInteresService;
        this.puntoInteresMapper = puntoInteresMapper;
    }

    /** Carga manual: POST con la ruta del CSV. Body: {"ruta":"C:/datos/puntos.csv"} */
    @PostMapping("/cargar")
    public CargaResponse cargar(@Valid @RequestBody RutaRequest request) {
        return new CargaResponse(puntoInteresService.cargar(request.aPath()));
    }

    
    /** Muestra los datos cargados en JSON. */
    // @GetMapping
    // public List<PuntoInteresResponse> listar() {
    //     return puntoInteresMapper.toResponse(puntoInteresService.listar());
    // }

    /** Añade un punto de interés a mano. Body: {"nombre":"...","categoria":"...","valoracion":4} */
    // @PostMapping
    // @ResponseStatus(HttpStatus.CREATED)
    // public PuntoInteresResponse anadir(@Valid @RequestBody PuntoInteresRequest request) {
    //     return puntoInteresMapper.toResponse(puntoInteresService.anadir(request));
    // }

    // /** Exporta los datos actuales a un fichero CSV nuevo. Body: {"ruta":"C:/datos/salida.csv"} */
    // @PostMapping("/exportar")
    // public ExportacionResponse exportar(@Valid @RequestBody RutaRequest request) {
    //     return new ExportacionResponse(puntoInteresService.exportar(request.aPath()), request.ruta());
    // }
}
