package com.sena.bloodbank.domain;

import com.sena.bloodbank.enums.TipoSangre;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "blood_inventory")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 10, name = "tipo_sangre")
    private TipoSangre tipoSangre;

    @Builder.Default
    @Column(nullable = false, name = "cantidad_total_ml")
    private Integer cantidadTotalMl = 0;

    @Builder.Default
    @Column(nullable = false, name = "unidades_disponibles")
    private Integer unidadesDisponibles = 0;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}