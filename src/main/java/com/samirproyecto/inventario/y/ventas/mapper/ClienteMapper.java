package com.samirproyecto.inventario.y.ventas.mapper;

import com.samirproyecto.inventario.y.ventas.dto.ClienteDTO;
import com.samirproyecto.inventario.y.ventas.model.Cliente;
import org.springframework.stereotype.Component;

import java.awt.*;

@Component
public class ClienteMapper {

    // Metodo para convertir una DTO  a una entidad, sin exponer datos sensibles de la entidad.
    public Cliente convertirDTOaEntidad(ClienteDTO clienteDTO){
        Cliente cliente = new Cliente();
        cliente.setNombreCliente(clienteDTO.getNombreCliente());
        cliente.setId(clienteDTO.getId());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefono(clienteDTO.getTelefono());
        return cliente;
    }
    // Metodo para convertir una Entidad a DTO.
    public ClienteDTO convertirEntidadADTO(Cliente cliente){
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setNombreCliente(cliente.getNombreCliente());
        clienteDTO.setId(cliente.getId());
        clienteDTO.setEmail(cliente.getEmail());
        clienteDTO.setTelefono(cliente.getTelefono());
        return clienteDTO;
    }
}
