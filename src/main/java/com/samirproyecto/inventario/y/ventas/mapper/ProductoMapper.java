package com.samirproyecto.inventario.y.ventas.mapper;

import com.samirproyecto.inventario.y.ventas.dto.ProductoDTO;
import com.samirproyecto.inventario.y.ventas.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    // Metodo para convertir una DTO  a una entidad, sin exponer datos sensibles de la entidad.
    public Producto convertirDTOaEntidad(ProductoDTO productoDTO){
        Producto producto = new Producto();
        producto.setId(productoDTO.getId());
        producto.setNombreProducto(productoDTO.getNombreProducto());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setStock(productoDTO.getStock());
        return producto;
    }

    // Metodo para convertir una entidad a DTO.
    public ProductoDTO convertirEntidadaDTO(Producto producto){
        ProductoDTO productoDTO = new ProductoDTO();
        productoDTO.setId(producto.getId());
        productoDTO.setNombreProducto(producto.getNombreProducto());
        productoDTO.setPrecio(producto.getPrecio());
        productoDTO.setStock(producto.getStock());
        return productoDTO;
    }

}
