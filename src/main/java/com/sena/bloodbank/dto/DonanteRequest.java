package com.sena.bloodbank.dto;

import com.sena.bloodbank.enums.TipoSangre;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DonanteRequest {

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String apellidos;

    @NotBlank(message = "El documento es obligatorio")
    @Size(max = 20, message = "Máximo 20 caracteres")
    private String documento;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha debe ser en el pasado")
    private LocalDate fechaNacimiento;

    @NotNull(message = "El tipo de sangre es obligatorio")
    private TipoSangre tipoSangre;

    @NotNull(message = "El peso es obligatorio")
    @Positive(message = "El peso debe ser positivo")
    @DecimalMin(value = "1.0", message = "Peso mínimo 1kg")
    private Double peso;

    @Size(max = 20, message = "Máximo 20 caracteres")
    private String telefono;

    @Email(message = "Correo electrónico inválido")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String correo;

    @Size(max = 200, message = "Máximo 200 caracteres")
    private String direccion;

    private LocalDate fechaUltimaDonacion;
}