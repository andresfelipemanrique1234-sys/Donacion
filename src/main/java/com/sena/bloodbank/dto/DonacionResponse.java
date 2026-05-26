package com.sena.bloodbank.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonacionResponse {

    private Long id;
    private String codigoDonacion;
    private Long donanteId;
    private String nombreDonante;
    private String documentoDonante;
    private Integer cantidadMl;
    private LocalDate fechaDonacion;
    private String observaciones;
    private LocalDateTime fechaRegistro;
}