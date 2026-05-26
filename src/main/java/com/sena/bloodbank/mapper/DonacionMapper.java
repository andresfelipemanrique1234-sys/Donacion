package com.sena.bloodbank.mapper;

import com.sena.bloodbank.domain.Donacion;
import com.sena.bloodbank.dto.DonacionRequest;
import com.sena.bloodbank.dto.DonacionResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DonacionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "codigoDonacion", ignore = true)
    @Mapping(target = "donante", ignore = true)
    @Mapping(target = "fechaDonacion", ignore = true)
    @Mapping(target = "fechaRegistro", ignore = true)
    Donacion toEntity(DonacionRequest request);

    @Mapping(source = "donante.id", target = "donanteId")
    @Mapping(source = "donante.nombres", target = "nombreDonante")
    @Mapping(source = "donante.documento", target = "documentoDonante")
    DonacionResponse toResponse(Donacion donacion);
}