package com.example.PruebaArq.adapters.driven.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.PruebaArq.adapters.driven.entity.ProductoEntidad;
import com.example.PruebaArq.domain.model.Producto;

@Mapper(componentModel = "spring")
public interface InProductoEntidadMapper {
    @Mapping(source = "proveedor", target = "proveedor")
    Producto toModel(ProductoEntidad productoEntidad);

    @Mapping(source = "proveedor", target = "proveedor")
    ProductoEntidad toEntity(Producto producto);
    List<Producto> toModelList(List<ProductoEntidad> productoEntidadList);
}
