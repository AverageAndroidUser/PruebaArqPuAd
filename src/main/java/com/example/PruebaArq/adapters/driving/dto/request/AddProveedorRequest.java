package com.example.PruebaArq.adapters.driving.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AddProveedorRequest {
    
    private final String Nombre;
    private final String Apellido;
    private final String NumCelular;
    private final String Direccion;
    private final String Correo;
    private final int CodPostal;
}
