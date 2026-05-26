package com.sena.bloodbank.mapper;

import com.sena.bloodbank.domain.Consentimiento;
import com.sena.bloodbank.dto.ConsentimientoRequest;
import com.sena.bloodbank.dto.ConsentimientoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConsentimientoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "donante", ignore = true)
    @Mapping(target = "fechaRegistro", ignore = true)
    Consentimiento toEntity(ConsentimientoRequest request);

    @Mapping(source = "donante.id", target = "donanteId")
    @Mapping(source = "donante.documento", target = "documentoDonante")
    @Mapping(source = "donante.nombres", target = "nombreDonante")
    ConsentimientoResponse toResponse(Consentimiento consentimiento);
}