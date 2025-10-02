package com.cajero.dto;

import lombok.Data;

@Data
public class OperacionResponse {
    private boolean exitoso;
    private String mensaje;
    private double saldoActual;

}
