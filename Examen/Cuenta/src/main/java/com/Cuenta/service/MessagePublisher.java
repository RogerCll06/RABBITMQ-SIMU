package com.Cuenta.service;

import com.Cuenta.dto.MovimientoDTO;
import com.Cuenta.entity.Cuenta;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class MessagePublisher {

    private final RabbitTemplate rabbitTemplate;
    private final Jackson2JsonMessageConverter messageConverter;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public void publishRetiroExitoso(String mensaje, Cuenta cuenta) {
        // Configurar el message converter
        rabbitTemplate.setMessageConverter(messageConverter);

        MovimientoDTO dto = new MovimientoDTO(
                "RETIRO_EXITOSO",
                cuenta.getCuentaid(),
                cuenta.getTitular(),
                cuenta.getTelefono(),
                cuenta.getSaldo(),
                mensaje
        );

        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.info("📤 Mensaje de retiro exitoso publicado: {}", dto);
    }

    public void publishDepositoExitoso(String mensaje, Cuenta cuenta) {
        // Configurar el message converter
        rabbitTemplate.setMessageConverter(messageConverter);

        MovimientoDTO dto = new MovimientoDTO(
                "DEPOSITO_EXITOSO",
                cuenta.getCuentaid(),
                cuenta.getTitular(),
                cuenta.getTelefono(),
                cuenta.getSaldo(),
                mensaje
        );

        rabbitTemplate.convertAndSend(exchange, routingKey, dto);
        log.info("📤 Mensaje de depósito exitoso publicado: {}", dto);
    }
}

