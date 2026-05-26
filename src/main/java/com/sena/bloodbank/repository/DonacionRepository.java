package com.sena.bloodbank.repository;

import com.sena.bloodbank.domain.Donacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonacionRepository extends JpaRepository<Donacion, Long> {
    
    List<Donacion> findByDonanteIdOrderByFechaDonacionDesc(Long donanteId);
    
    @Query("SELECT d FROM Donacion d WHERE d.donante.documento = :documento ORDER BY d.fechaDonacion DESC")
    List<Donacion> findByDonanteDocumento(@Param("documento") String documento);
}