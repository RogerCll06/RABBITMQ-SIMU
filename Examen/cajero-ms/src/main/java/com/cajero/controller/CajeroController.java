package com.cajero.controller;


import com.cajero.config.CuentaClient;
import com.cajero.dto.MovimientoDTO;
import com.cajero.dto.OperacionRequest;
import com.cajero.dto.OperacionResponse;
import com.cajero.events.NotificationSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cajero")
@RequiredArgsConstructor
@Slf4j
public class CajeroController {

    private final CuentaClient cuentaClient;


    private final NotificationSender notificationSender;

    @PostMapping("/operar")
    public ResponseEntity<OperacionResponse> operar(@RequestBody OperacionRequest request) {
        log.info("💳 Operación solicitada: {} de ${} para la cuenta {}",
                request.getTipoOperacion(), request.getMonto(), request.getNumeroCuenta());

        OperacionResponse response = cuentaClient.operar(request);

        if (response.isExitoso()) {
            // Crear DTO para notificación
            MovimientoDTO dto = new MovimientoDTO(
                    request.getTipoOperacion() + "_EXITOSO",
                    Long.parseLong(request.getNumeroCuenta()),
                    "Titular",   // Opcional: obtener del microservicio de cuentas
                    "999999999",
                    response.getSaldoActual(),
                    response.getMensaje()
            );

            // Enviar a la cola según tipo
            if ("RETIRO".equalsIgnoreCase(request.getTipoOperacion())) {
                notificationSender.sendRetiro(dto);
            } else if ("DEPOSITO".equalsIgnoreCase(request.getTipoOperacion())) {
                notificationSender.sendDeposito(dto);
            }
        }

        return response.isExitoso()
                ? ResponseEntity.ok(response)
                : ResponseEntity.badRequest().body(response);
    }

    @GetMapping("/saldo/{cuentaId}")
    public ResponseEntity<OperacionResponse> obtenerSaldo(@PathVariable String cuentaId) {
        log.info("💰 Consulta de saldo para la cuenta {}", cuentaId);

        OperacionResponse response = cuentaClient.obtenerSaldo(cuentaId);
        return response != null
                ? ResponseEntity.ok(response)
                : ResponseEntity.notFound().build();
    }

}