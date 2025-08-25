package com.example.PruebaArq.domain.spi;

import java.util.List;

import com.example.PruebaArq.domain.model.Producto;
import com.example.PruebaArq.domain.model.Proveedor;

public interface InProductoPersistancePort {
    void saveProducto(Producto producto);
    Producto getProductoByID(Long ID_Producto);
    List<Producto> getAllProductos(Integer page, Integer size);
    List<Producto> getAllProductosByProveedor(Proveedor proveedor, Integer page, Integer size);
    List<Producto> getAllProductosVendidos(Integer page, Integer size);
    Producto updateProducto(Producto producto);
    void deleteProductoByID(Long ID_Producto);
}
