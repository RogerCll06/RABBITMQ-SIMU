package com.Cuenta.controller;


import com.Cuenta.dto.OperacionRequest;
import com.Cuenta.dto.OperacionResponse;
import com.Cuenta.event.NotificationSender;
import com.Cuenta.service.CuentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService cuentaService;


    @PostMapping
    public ResponseEntity<OperacionResponse> procesarOperacion(@RequestBody OperacionRequest request) {
        OperacionResponse response = cuentaService.procesarOperacion(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{cuentaId}")
    public ResponseEntity<OperacionResponse> obtenerSaldo(@PathVariable String cuentaId) {
        Optional<Double> saldo = cuentaService.obtenerSaldo(cuentaId);
        if (saldo.isPresent()) {
            OperacionResponse response = new OperacionResponse();
            response.setExitoso(true);
            response.setSaldoActual(saldo.get());
            response.setMensaje("Consulta de saldo exitosa");
            return ResponseEntity.ok(response);
        } else {
            OperacionResponse response = new OperacionResponse();
            response.setExitoso(false);
            response.setMensaje("Cuenta no encontrada");
            return ResponseEntity.notFound().build();
        }
    }

}
