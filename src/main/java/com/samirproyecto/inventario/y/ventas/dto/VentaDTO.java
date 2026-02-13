package com.samirproyecto.inventario.y.ventas.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class VentaDTO {
    private Long id;
    private LocalDateTime fechaCreacion;
    private BigDecimal total;
    private Long clienteId;
    @NotEmpty(message = "La lista debe incluir almenos un producto")
    private List<DetaleVentaDTO> detalles;
    private List<Long> productosIds;


}
