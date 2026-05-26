package com.sena.bloodbank.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonacionRequest {

    @NotNull(message = "El ID del donante es obligatorio")
    private Long donanteId;

    @NotNull(message = "La cantidad en ml es obligatoria")
    @Positive(message = "La cantidad debe ser positiva")
    private Integer cantidadMl;

    @Size(max = 500, message = "Máximo 500 caracteres")
    private String observaciones;
}