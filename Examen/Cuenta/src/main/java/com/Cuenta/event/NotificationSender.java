package com.Cuenta.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationSender {
    private final RabbitTemplate rabbitTemplate;
    private final Jackson2JsonMessageConverter messageConverter;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;


    public void sendMessage(Object payload) {
        // Configurar el messageConverter del RabbitTemplate
        rabbitTemplate.setMessageConverter(messageConverter);

        // Enviar el objeto como JSON
        rabbitTemplate.convertAndSend(exchange, routingKey, payload);
        log.info("Mensaje enviado: {}", payload);
    }

}
