package com.sena.bloodbank.repository;

import com.sena.bloodbank.domain.Inventario;
import com.sena.bloodbank.enums.TipoSangre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    
    Optional<Inventario> findByTipoSangre(TipoSangre tipoSangre);
    
    boolean existsByTipoSangre(TipoSangre tipoSangre);
}