package com.example.PruebaArq.domain.model;

import com.example.PruebaArq.domain.exception.EmptyFieldException;
import com.example.PruebaArq.domain.util.DomainConstants;

import static java.util.Objects.requireNonNull;

public class Proveedor {
    private final Long ID_Proveedor;
    private final String Nombre;
    private final String Apellido;
    private final String NumCelular;
    private final String Direccion;
    private final String Correo;
    private final int CodPostal;

    public Proveedor(Long ID_Proveedor, String Nombre, String Apellido, String NumCelular, String Direccion, String Correo, int CodPostal) {
        if(Nombre.trim().isEmpty()){
            throw new EmptyFieldException(DomainConstants.field.NOMBRE.toString());
        }
        if(Apellido.trim().isEmpty()){
            throw new EmptyFieldException(DomainConstants.field.APELLIDO.toString());
        }
        if(NumCelular.trim().isEmpty()){
            throw new EmptyFieldException(DomainConstants.field.NUMCELULAR.toString());
        }
        if(Direccion.trim().isEmpty()){
            throw new EmptyFieldException(DomainConstants.field.DIRECCION.toString());
        }

        this.ID_Proveedor = ID_Proveedor;
        this.Nombre = requireNonNull(Nombre, DomainConstants.NOMBRE_NULO);
        this.Apellido = requireNonNull(Apellido, DomainConstants.APELLIDO_NULO);
        this.NumCelular = requireNonNull(NumCelular, DomainConstants.NUMCELULAR_NULO);
        this.Direccion = requireNonNull(Direccion, DomainConstants.DIRECCION_NULA);
        this.Correo = requireNonNull(Correo, DomainConstants.CORREO_NULO);
        this.CodPostal = CodPostal;
    }

    public Long getID_Proveedor() {
        return ID_Proveedor;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public String getNumCelular() {
        return NumCelular;
    }

    public String getDireccion() {
        return Direccion;
    }

    public String getCorreo() {
        return Correo;
    }

    public int getCodPostal() {
        return CodPostal;
    }

    
}
