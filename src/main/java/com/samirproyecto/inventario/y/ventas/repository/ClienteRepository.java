package com.samirproyecto.inventario.y.ventas.repository;

import com.samirproyecto.inventario.y.ventas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Long, Cliente> {
}
