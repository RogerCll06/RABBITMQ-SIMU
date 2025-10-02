package com.Cuenta.dto;

import lombok.Data;

@Data
public class OperacionRequest {
    private String numeroCuenta;   // ID de la cuenta como String
    private String tipoOperacion;  // "RETIRO" o "DEPOSITO"
    private Double monto;          // Monto a retirar o depositar
    private String lugar;          // Lugar de la operación (opcional)
}