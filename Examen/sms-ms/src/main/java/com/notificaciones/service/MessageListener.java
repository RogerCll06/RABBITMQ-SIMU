package com.notificaciones.service;

import com.notificaciones.dto.MovimientoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageListener {

    @RabbitListener(queues = "${rabbitmq.queue.notificacion.name}")
    public void receiveMessage(MovimientoDTO movimiento) {
        log.info("📩 Mensaje recibido en SMSMS: {}", movimiento);
        
        // Simular envío de SMS con los datos del movimiento
        String mensajeSMS = String.format(
            "SMS: %s para cuenta %d. Titular: %s. Nuevo saldo: $%.2f. %s",
            movimiento.getTipo(),
            movimiento.getCuentaId(),
            movimiento.getTitular(),
            movimiento.getSaldo(),
            movimiento.getMensaje()
        );
        
        log.info("🚀 SMS enviado: {}", mensajeSMS);
    }
}
