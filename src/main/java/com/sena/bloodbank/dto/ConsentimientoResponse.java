package com.sena.bloodbank.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsentimientoResponse {

    private Long id;
    private Long donanteId;
    private String documentoDonante;
    private String nombreDonante;
    private Boolean aceptaConsentimiento;
    private String firmaConsentimiento;
    private LocalDateTime fechaRegistro;
}