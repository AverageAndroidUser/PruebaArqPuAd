package com.example.PruebaArq.adapters.driven.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.PruebaArq.adapters.driven.entity.ProveedorEntidad;
import com.example.PruebaArq.domain.model.Proveedor;

@Mapper(componentModel = "spring")
public interface InProveedorEntidadMapper {
    Proveedor toModel(ProveedorEntidad proveedorEntidad);
    ProveedorEntidad toEntity(Proveedor proveedor);
    List<Proveedor> toModelList(List<ProveedorEntidad> proveedorEntidadList);
}
