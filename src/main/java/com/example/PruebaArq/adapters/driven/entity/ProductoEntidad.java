package com.example.PruebaArq.adapters.driven.entity;

import java.math.BigDecimal;

import com.example.PruebaArq.domain.model.Proveedor;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "productos")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductoEntidad {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID_Producto;
    
    private String Nombre;
    private int Cantidad;
    private BigDecimal Precio;
    private String Comentario;

    @ManyToOne
    @JoinColumn(name = "ID_Proveedor")
    private Proveedor Proveedor;
}
