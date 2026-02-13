package com.samirproyecto.inventario.y.ventas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    //Relacion entre producto -> detalleventa.
    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    //Relacion entre venta -> detalleventa.
    @ManyToOne
    @JoinColumn(name = "venta_id")
    private Venta venta;


}
