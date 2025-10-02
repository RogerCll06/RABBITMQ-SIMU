package com.cajero.events;

import com.cajero.dto.MovimientoDTO;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationSender {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;


    public void sendRetiro(MovimientoDTO dto) {
        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.info("📤 Mensaje de RETIRO enviado como JSON: {}", dto);
    }

    public void sendDeposito(MovimientoDTO dto) {
        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.info("📤 Mensaje de DEPOSITO enviado como JSON: {}", dto);
    }

    public void sendMessage(String mensaje) {
        rabbitTemplate.convertAndSend(exchange, routingKey, mensaje);
        log.info("📤 Mensaje de texto enviado: {}", mensaje);
    }
    }