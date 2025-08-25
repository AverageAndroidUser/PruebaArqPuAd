package com.example.PruebaArq.domain.model;

import java.math.BigDecimal;

import com.example.PruebaArq.domain.exception.EmptyFieldException;
import com.example.PruebaArq.domain.util.DomainConstants;

import static java.util.Objects.requireNonNull;

public class Producto {
    private final Long ID_Producto;
    private final String Nombre;
    private final int Cantidad;
    private final BigDecimal Precio;
    private final String Comentario;
    private Proveedor Proveedor;

    public Producto(Long ID_Producto, String Nombre, int Cantidad, BigDecimal Precio, String Comentario, Proveedor proveedor) {
        if(Nombre.trim().isEmpty()){
            throw new EmptyFieldException(DomainConstants.field.NOMBRE.toString());
        }
        if(Cantidad < 0){
            throw new EmptyFieldException(DomainConstants.field.CANTIDAD.toString());
        }
        if(Precio.compareTo(BigDecimal.ZERO) < 0){
            throw new EmptyFieldException(DomainConstants.field.PRECIO.toString());
        }

        this.ID_Producto = ID_Producto;
        this.Nombre =  requireNonNull(Nombre, DomainConstants.NOMBRE_NULO);
        this.Cantidad = requireNonNull(Cantidad, DomainConstants.CANTIDAD_NULA);
        this.Precio = requireNonNull(Precio, DomainConstants.PRECIO_NULO);
        this.Comentario = Comentario;
        this.Proveedor = requireNonNull(Proveedor, DomainConstants.PROVEEDOR_NULO);
    }

    public Long getID_Producto() {
        return ID_Producto;
    }

    public String getNombre() {
        return Nombre;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public BigDecimal getPrecio() {
        return Precio;
    }

    public String getComentario() {
        return Comentario;
    }

    public Proveedor getProveedor() {
        return Proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.Proveedor = proveedor;
    }

    

}
