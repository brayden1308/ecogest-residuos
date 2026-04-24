package com.ecogest.ecogestresiduos.dto;

import com.ecogest.ecogestresiduos.enums.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioCreateDTO(

        @NotBlank
        @Size(min = 2, max = 100)
        String nombre,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 6)
        String password,

        TipoUsuario tipoUsuario,

        String telefono,
        String direccion
) { }
