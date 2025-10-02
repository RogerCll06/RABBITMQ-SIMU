package com.cajero.config;

import com.cajero.dto.OperacionRequest;
import com.cajero.dto.OperacionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "cuenta-ms", url = "http://localhost:8083/api/cuentas")
public interface CuentaClient {

    @PostMapping
    OperacionResponse operar(@RequestBody OperacionRequest request);

    // Consultar saldo de una cuenta
    @GetMapping("/{cuentaId}")
    OperacionResponse obtenerSaldo(@PathVariable("cuentaId") String cuentaId);


}
