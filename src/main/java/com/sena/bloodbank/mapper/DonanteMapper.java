package com.sena.bloodbank.mapper;

import com.sena.bloodbank.domain.Donante;
import com.sena.bloodbank.dto.DonanteRequest;
import com.sena.bloodbank.dto.DonanteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DonanteMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "donaciones", ignore = true)
    @Mapping(target = "consentimiento", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    Donante toEntity(DonanteRequest request);

    @Mapping(target = "donaciones", ignore = true)
    @Mapping(target = "consentimiento", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    void updateEntityFromRequest(DonanteRequest request, @MappingTarget Donante donante);

    @Mapping(source = "consentimiento.aceptaConsentimiento", target = "aceptaConsentimiento")
    @Mapping(source = "consentimiento.firmaConsentimiento", target = "firmaConsentimiento")
    DonanteResponse toResponse(Donante donante);
}