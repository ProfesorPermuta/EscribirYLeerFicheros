package com.permuta.rwfiles.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.permuta.rwfiles.dto.request.PuntoInteresRequest;
import com.permuta.rwfiles.dto.response.PuntoInteresResponse;
import com.permuta.rwfiles.model.PuntoInteres;
import com.permuta.rwfiles.model.TipoCategoria;

/** MapStruct genera la implementación en tiempo de compilación (campos con el mismo nombre). */
@Mapper(componentModel = "spring")
public interface PuntoInteresMapper {

    /** El request no trae id: queda a 0 y habrá que asignarlo antes de guardar (el repository aún no lo hace). */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "nombre", qualifiedByName = "recortar")
    @Mapping(target = "categoria", qualifiedByName = "textoACategoria")
    PuntoInteres toModel(PuntoInteresRequest request);

    PuntoInteresResponse toResponse(PuntoInteres punto);

    List<PuntoInteresResponse> toResponse(List<PuntoInteres> puntos);

    @Named("recortar")
    default String recortar(String texto) {
        return texto == null ? null : texto.trim();
    }

    /** Convierte el texto del request en el enum, sin distinguir mayúsculas ni espacios sobrantes. */
    @Named("textoACategoria")
    default TipoCategoria textoACategoria(String texto) {
        return TipoCategoria.desdeTexto(texto);
    }
}
