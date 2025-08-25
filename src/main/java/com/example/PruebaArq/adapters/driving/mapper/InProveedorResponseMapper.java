package com.example.PruebaArq.adapters.driving.mapper;

import org.mapstruct.Mapper;

import com.example.PruebaArq.adapters.driving.dto.response.ProveedorResponse;
import com.example.PruebaArq.domain.model.Proveedor;

@Mapper(componentModel = "spring")
public interface InProveedorResponseMapper {
    ProveedorResponse toProveedorResponse(Proveedor proveedor);
}
