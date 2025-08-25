package com.example.PruebaArq.domain.util;

public final class DomainConstants {
    private DomainConstants() {
        throw new IllegalStateException("Utility class");
    }

    public enum field{
        NOMBRE,
        CANTIDAD,
        PRECIO,
        APELLIDO,
        NUMCELULAR,
        DIRECCION,
        CORREO
    }
    //Productos
    public static final String NOMBRE_NULO = "El nombre no puede ser nulo";
    public static final String CANTIDAD_NULA = "La cantidad no puede ser inferior a 0";
    public static final String PRECIO_NULO = "El precio no puede ser inferior a 0";
    public static final String PROVEEDOR_NULO = "El proveedor no puede ser nulo";

    //Proveedores
    public static final String APELLIDO_NULO = "El apellido no puede ser nulo";
    public static final String NUMCELULAR_NULO = "El numero de celular no puede ser nulo";
    public static final String DIRECCION_NULA = "La direccion no puede ser nula";
    public static final String CORREO_NULO = "El correo no puede ser nulo";

    
}
