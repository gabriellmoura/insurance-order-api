package com.ensurance.order.queues.publishers;

import com.ensurance.order.dto.response.InsuranceResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQPolicyEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(RabbitMQPolicyEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    @Value("${acme.rabbitmq.exchange}")
    private String exchange;

    public RabbitMQPolicyEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(InsuranceResponseDTO policy) {
        String routingKey = resolveRoutingKey(policy);

        log.info("Publishing event for policy={} status={} routingKey={}",
                policy.id(), policy.status(), routingKey);

        rabbitTemplate.convertAndSend(exchange, routingKey, policy);
    }

    private String resolveRoutingKey(InsuranceResponseDTO policy) {
        return switch (policy.status()) {
            case RECEIVED  -> "order.received";
            case VALIDATED -> "order.validated";
            case PENDING   -> "order.pending";
            case APPROVED  -> "order.approved";
            case REJECTED  -> "order.rejected";
            case CANCELLED -> "order.cancelled";
        };
    }
}
