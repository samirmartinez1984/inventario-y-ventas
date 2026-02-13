package com.samirproyecto.inventario.y.ventas.repository;

import com.samirproyecto.inventario.y.ventas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Long, Venta> {
}
