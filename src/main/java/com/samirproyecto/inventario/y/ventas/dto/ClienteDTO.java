package com.samirproyecto.inventario.y.ventas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteDTO {

    private Long id;
    @NotBlank(message = "El nombre del cliente no puede estar vacio")
    private String nombreCliente;
    @NotBlank(message = "El numero del cliente no puede estar vacio")
    private String telefono;
    @Email(message = "El formato del cliente no es valido")
    private String email;
}
