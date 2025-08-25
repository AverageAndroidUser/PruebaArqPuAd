package com.example.PruebaArq.adapters.driving.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.PruebaArq.adapters.driving.dto.response.ProductoResponse;
import com.example.PruebaArq.domain.model.Producto;

@Mapper(componentModel = "spring")
public interface InProductoResponseMapper {
    @Mapping(source = "proveedor", target = "Proveedor")
    ProductoResponse productoToResponse(Producto producto);   
}
