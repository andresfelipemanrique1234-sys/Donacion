package com.sena.bloodbank.dto;

import com.sena.bloodbank.enums.TipoSangre;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventarioResponse {

    private Long id;
    private TipoSangre tipoSangre;
    private String tipoSangreTexto;
    private Integer cantidadTotalMl;
    private Integer unidadesDisponibles;
    private LocalDateTime fechaActualizacion;
}