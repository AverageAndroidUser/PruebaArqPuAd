package com.example.PruebaArq.adapters.driving.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.PruebaArq.adapters.driving.dto.request.AddProductoRequest;
import com.example.PruebaArq.adapters.driving.dto.request.UpdateProductoRequest;
import com.example.PruebaArq.domain.model.Producto;

@Mapper(componentModel = "spring")
public interface InProductoRequestMapper{
    
    @Mapping(target = "ID_Producto", ignore = true)
    @Mapping(source = "proveedor", target = "proveedor")
    Producto addRequestToProducto(AddProductoRequest addProductoRequest);
    
    @Mapping(source = "proveedor", target = "proveedor")
    Producto updateRequestToProducto(UpdateProductoRequest updateProductoRequest);
}
