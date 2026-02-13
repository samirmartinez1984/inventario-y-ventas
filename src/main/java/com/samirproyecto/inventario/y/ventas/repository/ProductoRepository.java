package com.samirproyecto.inventario.y.ventas.repository;

import com.samirproyecto.inventario.y.ventas.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Long, Producto> {
}
