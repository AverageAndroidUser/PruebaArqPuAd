package com.example.PruebaArq.domain.api.usecase;

import java.util.List;

import com.example.PruebaArq.domain.api.InProveedorServicePort;
import com.example.PruebaArq.domain.model.Proveedor;
import com.example.PruebaArq.domain.spi.InProveedorPersistancePort;

public class ProveedorUseCase implements InProveedorServicePort{

    private InProveedorPersistancePort proveedorPersistancePort;

    @Override
    public void saveProveedor(Proveedor proveedor) {
        proveedorPersistancePort.saveProveedor(proveedor);
    }

    @Override
    public Proveedor getProveedorByID(Long ID_Proveedor) {
        return proveedorPersistancePort.getProveedorByID(ID_Proveedor);
    }

    @Override
    public List<Proveedor> getAllProveedor(Integer page, Integer size) {
        return proveedorPersistancePort.getAllProveedor(page, size);
    }

    @Override
    public Proveedor updateProveedor(Proveedor proveedor) {
        return proveedorPersistancePort.updateProveedor(proveedor);
    }

    @Override
    public void deleteProveedorByID(Long ID_Proveedor) {
        proveedorPersistancePort.deleteProveedorByID(ID_Proveedor);
    }
    
}
