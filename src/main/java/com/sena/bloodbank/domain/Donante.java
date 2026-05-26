package com.sena.bloodbank.domain;

import com.sena.bloodbank.enums.TipoSangre;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "donors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Donante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(nullable = false, unique = true, length = 20)
    private String documento;

    @Column(nullable = false, name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10, name = "tipo_sangre")
    private TipoSangre tipoSangre;

    @Column(nullable = false)
    private Double peso;

    @Column(length = 20)
    private String telefono;

    @Column(length = 100)
    private String correo;

    @Column(length = 200)
    private String direccion;

    @Column(name = "fecha_ultima_donacion")
    private LocalDate fechaUltimaDonacion;

    @OneToMany(mappedBy = "donante", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Donacion> donaciones = new ArrayList<>();

    @OneToOne(mappedBy = "donante", cascade = CascadeType.ALL, orphanRemoval = true)
    private Consentimiento consentimiento;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    public void agregarDonacion(Donacion donacion) {
        donaciones.add(donacion);
        donacion.setDonante(this);
    }

    public void removerDonacion(Donacion donacion) {
        donaciones.remove(donacion);
        donacion.setDonante(null);
    }

    public void asignarConsentimiento(Consentimiento consentimiento) {
        this.consentimiento = consentimiento;
        consentimiento.setDonante(this);
    }
}
