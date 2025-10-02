package com.Cuenta.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoDTO {
    private String tipo;      // "RETIRO_EXITOSO" o "DEPOSITO_EXITOSO"
    private long cuentaId;
    private String titular;
    private String telefono;
    private double saldo;
    private String mensaje;   // Texto adicional
}