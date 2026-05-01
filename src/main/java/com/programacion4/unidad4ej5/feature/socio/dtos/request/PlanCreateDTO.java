package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import java.util.List;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data

public class PlanCreateDTO {

    @NotBlank(message = "El objetivo es obligatorio")
    @Size(min = 10, max = 200, message = "El objetivo debe tener entre 10 y 200 caracteres")
    private String objetivo;

    @Min(value = 1, message = "La frecuencia semanal no puede ser menor a 1")
    @Max(value = 7, message = "La frecuencia semanal no puede ser mayor a 7")
    private int frecuencia_semanal;

    @DecimalMin(value = "30.0", message = "El peso inicial no puede ser menor a 30.0 kg")
    @DecimalMax(value = "250.0", message = "El peso inicial no puede ser mayor a 250.0 kg")
    private double peso_inicial;

    @DecimalMin(value = "1.0", message = "La altura no puede ser menor a 1.0 m")
    @DecimalMax(value = "2.5", message = "La altura no puede ser mayor a 2.5 m")
    private double altura;

    @NotEmpty(message = "La lista de ejercicios no puede estar vacía")
    @Size(min = 3, message = "Debe haber al menos 3 ejercicios")
    private List<String> ejercicios;
}