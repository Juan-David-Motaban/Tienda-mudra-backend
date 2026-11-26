package com.backend.tienda_mudra.dto;

import lombok.Data;
import java.util.List;

@Data
public class CrearOrdenRequest {
    private DatosCheckout datos;
    private List<ItemCarritoDTO> carrito;
    private boolean exito = true;

    @Data
    public static class DatosCheckout {
        private String nombre;
        private String apellidos;
        private String correo;
        private String calle;
        private String departamento;
        private String region;
        private String comuna;
        private String indicaciones;
    }

    @Data
    public static class ItemCarritoDTO {
        private String id;
        private Integer cant;
    }
}