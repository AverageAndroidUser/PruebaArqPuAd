package com.example.PruebaArq.adapters.driven.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "proveedor")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProveedorEntidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID_Proveedor;
    
    private String Nombre;
    private String Apellido;
    private String NumCelular;
    private String Direccion;
    private String Correo;
    private int CodPostal;
    
}
