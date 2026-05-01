package com.programacion4.unidad4ej5.feature.socio.dtos.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.programacion4.unidad4ej5.feature.socio.model.TipoPago;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data

public class PagoRequestDTO {
    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "1000.00", message = "El monto no puede ser menor a 1000.00")
    @Digits(integer = 10, fraction = 2, message = "El monto debe tener como máximo 2 decimales")
    private BigDecimal monto;

    @NotBlank(message = "El código de transacción es obligatorio")
    @Pattern(regexp = "^PAY-[A-Z0-9]{4}-[A-Z0-9]{4}$",message = "El código debe tener el formato PAY-XXXX-XXXX (letras mayúsculas y números)"
)
private String codigoTransaccion;

    @NotNull(message = "La fecha de vencimiento es obligatoria")
    @Future(message = "La fecha de vencimiento debe ser futura")
    private LocalDate fechaVencimiento;

    @NotNull(message = "El tipo de pago es obligatorio")
    private TipoPago tipoPago;
}

