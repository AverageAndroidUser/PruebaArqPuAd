package com.example.PruebaArq.adapters.driven.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PruebaArq.adapters.driven.entity.ProveedorEntidad;


public interface ProveedorRepositorio extends JpaRepository<ProveedorEntidad, Long>{
    Optional<ProveedorEntidad> findByID_Proveedor(Long iD_Proveedor);
    Page<ProveedorEntidad> findAll(Pageable pageable);
    
}
