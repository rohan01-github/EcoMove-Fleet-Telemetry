package com.springboot.Ecomove.Producer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.springboot.Ecomove.Dto.TelemetryPayload;

@Service
public class TelemetryProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(TelemetryProducer.class);
    private final KafkaTemplate<String, TelemetryPayload> kafkaTemplate;

    public TelemetryProducer(KafkaTemplate<String, TelemetryPayload> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendTelemetryData(TelemetryPayload payload) {
        LOGGER.info("Producing event to Kafka Topic 'vehicle-telemetry' for Vehicle: {}", payload.vehicleId());
        kafkaTemplate.send("telemetry-topic", payload.vehicleId(), payload);
    }
    
}
