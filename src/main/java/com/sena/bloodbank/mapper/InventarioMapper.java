package com.sena.bloodbank.mapper;

import com.sena.bloodbank.domain.Inventario;
import com.sena.bloodbank.dto.InventarioResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InventarioMapper {

    @Mapping(source = "tipoSangre.valor", target = "tipoSangreTexto")
    InventarioResponse toResponse(Inventario inventario);
}