package com.Cuenta.service.impl;

import com.Cuenta.dto.OperacionRequest;
import com.Cuenta.dto.OperacionResponse;
import com.Cuenta.entity.Cuenta;
import com.Cuenta.repository.CuentaRepository;
import com.Cuenta.service.CuentaService;
import com.Cuenta.service.MessagePublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class CuentaServiceImpl  implements CuentaService {
    private final CuentaRepository cuentaRepository;
    private final MessagePublisher messagePublisher;

    @Override
    public OperacionResponse procesarOperacion(OperacionRequest request) {
        OperacionResponse response = new OperacionResponse();

        try {
            // Actualizar saldo según tipo de operación
            actualizarSaldo(request.getNumeroCuenta(), request.getMonto(), request.getTipoOperacion());

            // Obtener la cuenta actualizada
            Cuenta cuenta = cuentaRepository.findById(Long.parseLong(request.getNumeroCuenta()))
                    .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

            response.setExitoso(true);
            response.setMensaje(request.getTipoOperacion() + " exitoso");
            response.setSaldoActual(cuenta.getSaldo());

            log.info("{} procesado correctamente para la cuenta {}: saldo actual = {}",
                    request.getTipoOperacion(), request.getNumeroCuenta(), cuenta.getSaldo());

            // 🔔 Enviar notificación vía RabbitMQ
            if ("RETIRO".equalsIgnoreCase(request.getTipoOperacion())) {
                messagePublisher.publishRetiroExitoso("Retiro exitoso", cuenta);
            } else if ("DEPOSITO".equalsIgnoreCase(request.getTipoOperacion())) {
                messagePublisher.publishDepositoExitoso("Depósito exitoso", cuenta);
            }

        } catch (RuntimeException ex) {
            response.setExitoso(false);
            response.setMensaje(ex.getMessage());
            cuentaRepository.findById(Long.parseLong(request.getNumeroCuenta()))
                    .ifPresent(c -> response.setSaldoActual(c.getSaldo()));

            log.error("Error procesando {} para la cuenta {}: {}",
                    request.getTipoOperacion(), request.getNumeroCuenta(), ex.getMessage());
        }

        return response;
    }

    @Override
    public void actualizarSaldo(String cuentaId, Double monto, String tipoOperacion) {
        Cuenta cuenta = cuentaRepository.findById(Long.parseLong(cuentaId))
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        if ("RETIRO".equalsIgnoreCase(tipoOperacion)) {
            if (cuenta.getSaldo() >= monto) {
                cuenta.setSaldo(cuenta.getSaldo() - monto);
            } else {
                throw new RuntimeException("Saldo insuficiente");
            }
        } else if ("DEPOSITO".equalsIgnoreCase(tipoOperacion)) {
            cuenta.setSaldo(cuenta.getSaldo() + monto);
        } else {
            throw new RuntimeException("Tipo de operación inválido");
        }

        cuentaRepository.save(cuenta);
        log.info("Saldo actualizado para la cuenta {}: nuevo saldo = {}", cuentaId, cuenta.getSaldo());
    }

    @Override
    public Optional<Double> obtenerSaldo(String cuentaId) {
        return cuentaRepository.findById(Long.parseLong(cuentaId))
                .map(Cuenta::getSaldo);
    }

}
