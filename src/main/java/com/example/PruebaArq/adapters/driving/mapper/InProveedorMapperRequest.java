package com.example.PruebaArq.adapters.driving.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.PruebaArq.adapters.driving.dto.request.AddProveedorRequest;
import com.example.PruebaArq.adapters.driving.dto.request.UpdateProveedorRequest;
import com.example.PruebaArq.domain.model.Proveedor;

@Mapper(componentModel = "spring")
public interface InProveedorMapperRequest {

    @Mapping(target = "ID_Proveedor", ignore = true)
    Proveedor toProveedor(AddProveedorRequest addProveedorRequest);

    Proveedor toProveedor(UpdateProveedorRequest updateProveedorRequest);
    
}
