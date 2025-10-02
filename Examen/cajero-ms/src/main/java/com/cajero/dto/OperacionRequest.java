package com.cajero.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OperacionRequest {
    private double monto;
    private String lugar;
    private String numeroCuenta;
    private String tipoOperacion; // "retiro" o "deposito"
}