package com.Cuenta.service;

import com.Cuenta.dto.OperacionRequest;
import com.Cuenta.dto.OperacionResponse;

import java.util.Optional;

public interface CuentaService {

    OperacionResponse procesarOperacion(OperacionRequest request);

    void actualizarSaldo(String cuentaId, Double monto, String tipoOperacion);

    Optional<Double> obtenerSaldo(String cuentaId);

}

