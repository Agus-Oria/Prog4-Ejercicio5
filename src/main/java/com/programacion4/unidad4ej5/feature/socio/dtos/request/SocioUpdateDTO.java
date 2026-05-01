package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import org.hibernate.validator.constraints.URL;


import com.programacion4.unidad4ej5.feature.socio.validation.OnUpdate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SocioUpdateDTO {

    @NotNull(message = "El ID es obligatorio para actualizar", groups = OnUpdate.class)
    private Long id;

    @URL(
        message = "La foto debe ser un enlace válido",
        groups = {OnUpdate.class}
    )
    private String urlFoto;

    @Pattern(
        regexp = "^[^\\s]{3,15}$",
        message = "El alias debe tener entre 3 y 15 caracteres y no contener espacios",
        groups = {OnUpdate.class}
    )
    private String alias;
}
