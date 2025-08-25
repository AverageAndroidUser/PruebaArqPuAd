package com.example.PruebaArq.adapters.driven.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PruebaArq.adapters.driven.entity.ProductoEntidad;
import com.example.PruebaArq.domain.model.Proveedor;


public interface ProductoRepositorio extends JpaRepository<ProductoEntidad, Long>{
    Optional<ProductoEntidad> findByID_Producto(Long iD_Producto);
    Page<ProductoEntidad> findAll(Pageable pageable);
    Page<ProductoEntidad> findByProveedor_ID_Proveedor(Proveedor proveedor, Pageable pageable);
    Page<ProductoEntidad> findAllByQuantityLessThanEqual(int Cantidad, Pageable pageable);
}
