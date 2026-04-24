package com.ecogest.ecogestresiduos.dto;

import com.ecogest.ecogestresiduos.enums.TipoResiduo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ReporteCreateDTO(

        @NotBlank
        @Size(min = 5, max = 100)
        String titulo,

        @NotBlank
        @Size(min = 10, max = 500)
        String descripcion,

        @NotNull
        TipoResiduo tipoResiduo,

        @NotBlank
        String direccion,

        Double latitud,
        Double longitud,

        @NotNull
        Long usuarioId
) { }
