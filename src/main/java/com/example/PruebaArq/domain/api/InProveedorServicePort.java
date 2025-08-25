package com.example.PruebaArq.domain.api;

import java.util.List;

import com.example.PruebaArq.domain.model.Proveedor;

public interface InProveedorServicePort {
    void saveProveedor(Proveedor proveedor);
    Proveedor getProveedorByID(Long ID_Proveedor);
    List<Proveedor> getAllProveedor(Integer page, Integer size);
    Proveedor updateProveedor(Proveedor proveedor);
    void deleteProveedorByID(Long ID_Proveedor);
}
