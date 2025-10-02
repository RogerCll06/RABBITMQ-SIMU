package com.Cuenta.dto;


import lombok.Data;

@Data
public class OperacionResponse {
    private boolean exitoso;       // true si la operación fue exitosa
    private String mensaje;        // Mensaje de resultado ("Retiro exitoso", "Saldo insuficiente", etc.)
    private double saldoActual;    // Saldo actualizado de la cuenta
}