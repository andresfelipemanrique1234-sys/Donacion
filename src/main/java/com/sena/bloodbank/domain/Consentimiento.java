package com.sena.bloodbank.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "consents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Consentimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donante_id", nullable = false, unique = true)
    private Donante donante;

    @Column(nullable = false, name = "acepta_consentimiento")
    private Boolean aceptaConsentimiento;

    @Column(nullable = false, columnDefinition = "TEXT", name = "firma_consentimiento")
    private String firmaConsentimiento;

    @CreationTimestamp
    @Column(name = "fecha_registro", updatable = false)
    private LocalDateTime fechaRegistro;
}