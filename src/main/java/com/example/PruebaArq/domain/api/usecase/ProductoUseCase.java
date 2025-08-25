package com.example.PruebaArq.domain.api.usecase;

import java.util.List;

import com.example.PruebaArq.domain.api.InProductoServicePort;
import com.example.PruebaArq.domain.model.Producto;
import com.example.PruebaArq.domain.model.Proveedor;
import com.example.PruebaArq.domain.spi.InProductoPersistancePort;

public class ProductoUseCase implements InProductoServicePort{
    
    private InProductoPersistancePort productoPersistancePort;

    @Override
    public void saveProducto(Producto producto) {
        productoPersistancePort.saveProducto(producto);
    }

    @Override
    public Producto getProductoByID(Long ID_Producto) {
        return productoPersistancePort.getProductoByID(ID_Producto);
    }

    @Override
    public List<Producto> getAllProductos(Integer page, Integer size) {
        return productoPersistancePort.getAllProductos(page, size);
    }

    @Override
    public List<Producto> getAllProductosByProveedor(Proveedor proveedor, Integer page, Integer size) {
        return productoPersistancePort.getAllProductosByProveedor(proveedor, page, size);
    }

    @Override
    public List<Producto> getAllProductosVendidos(Integer page, Integer size) {
        return productoPersistancePort.getAllProductosVendidos(page, size);
    }

    @Override
    public Producto updateProducto(Producto producto) {
        return productoPersistancePort.updateProducto(producto);
    }

    @Override
    public void deleteProductoByID(Long ID_Producto) {
        productoPersistancePort.deleteProductoByID(ID_Producto);
    }
    
}
