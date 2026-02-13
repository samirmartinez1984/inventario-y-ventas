package com.samirproyecto.inventario.y.ventas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class DetaleVentaDTO {

    private Long id;
    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser almenos 1")
    private Integer cantidad;
    @NotNull(message = "El precio es obligatorio")
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
    private Long productoId;
    private Long ventaId;
}
