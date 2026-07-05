package com.springboot.Ecomove.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.Ecomove.Dto.TelemetryPayload;
import com.springboot.Ecomove.Producer.TelemetryProducer;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {
    
    private final TelemetryProducer telemetryProducer;

    public TelemetryController(TelemetryProducer telemetryProducer) {
        this.telemetryProducer = telemetryProducer;
    }

    @PostMapping
    public ResponseEntity<String> sendTelemetryData(@RequestBody TelemetryPayload payload) {
        telemetryProducer.sendTelemetryData(payload);
        return ResponseEntity.accepted().body("Telemetry data sent to Kafka topic.");
    }
}
