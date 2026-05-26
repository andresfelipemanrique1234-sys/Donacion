package com.sena.bloodbank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsentimientoRequest {

    @NotNull(message = "El ID del donante es obligatorio")
    private Long donanteId;

    @NotNull(message = "Debe aceptar el consentimiento")
    private Boolean aceptaConsentimiento;

    @NotBlank(message = "La firma es obligatoria")
    private String firmaConsentimiento;
}