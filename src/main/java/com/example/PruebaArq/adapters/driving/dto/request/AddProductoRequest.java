package com.example.PruebaArq.adapters.driving.dto.request;

import java.math.BigDecimal;

import com.example.PruebaArq.domain.model.Proveedor;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AddProductoRequest {

    private final String Nombre;
    private final int Cantidad;
    private final BigDecimal Precio;
    private final String Comentario;
    private Proveedor Proveedor;
}
