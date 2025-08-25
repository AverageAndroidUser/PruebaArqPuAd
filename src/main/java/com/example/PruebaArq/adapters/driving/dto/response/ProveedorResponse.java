package com.example.PruebaArq.adapters.driving.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ProveedorResponse {
    private final Long ID_Proveedor;
    private final String Nombre;
    private final String Apellido;
    private final String NumCelular;
    private final String Direccion;
    private final String Correo;
    private final int CodPostal;
}
