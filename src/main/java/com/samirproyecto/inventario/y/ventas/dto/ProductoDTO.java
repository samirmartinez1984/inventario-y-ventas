package com.samirproyecto.inventario.y.ventas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductoDTO {
    private Long id;
    @NotBlank(message = "El nombre del producto no puede estar vacio")
    private String nombreProducto;
    @NotNull(message = "El precio del producto no puede ser nulo")
    private BigDecimal precio;
    @NotNull(message = "El stock del inventario no puede ser nulo")
    private Integer stock;

}
