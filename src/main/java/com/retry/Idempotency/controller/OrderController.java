package com.retry.Idempotency.controller;

import com.retry.Idempotency.dtos.CreateOrderRequestDto;
import com.retry.Idempotency.dtos.OrderResponseDto;
import com.retry.Idempotency.model.IdempotencyKey;
import com.retry.Idempotency.service.IdempotencyKeyService;
import com.retry.Idempotency.service.OrderService;
import jakarta.persistence.RollbackException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/")
@RequiredArgsConstructor
public class OrderController {


    //private final KafkaProducerService kafkaProducerService;
    private final OrderService ordersService;
    private final IdempotencyKeyService idempotencyKeyService;


    @PostMapping
    public ResponseEntity<?> createOrder(
            @RequestHeader("X-Idempotency-Key") String idempotencyKeyHeader,
            @RequestBody CreateOrderRequestDto orderData) {

        // Log the order information
        log.info("Processing order creation request");

        IdempotencyKey idempotencyKey;
        try {
            idempotencyKey = idempotencyKeyService.getOrCreateIdempotencyKeyByKeyAndUserId(
                    idempotencyKeyHeader,
                    orderData.getEmail());        }
        catch (IllegalStateException | RollbackException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                    Map.of(
                            "message", "Duplicate order request detected. This request has already been processed.",
                            "status", "duplicate"
                    )
            );
        }

        log.info("Idempotency key: {}", idempotencyKey.getIdempotencyKey());

        OrderResponseDto response = ordersService.createOrder(orderData);
        return ResponseEntity.ok(response);

        //TODO INCASE YOU MIGHT WANT TO USE KAFKA
       // Long orderId = ordersService.createOrder(orderData);

        // Emit Kafka event
//        OrderCreatedEventDto eventDto = OrderCreatedEventDto.builder()
//                // ...add data
//                .build();
//        kafkaProducerService.sendMessage("orders-topic", eventDto);
//        log.info("Kafka event emitted to orders-topic");
//
//        // Return a simple response
//        Map<String, String> response = Map.of(
//                "orderId", orderId.toString(),
//                "message", "Order request received, logged and Kafka event emitted successfully",
//                "status", "processed");
//
//        log.info("Order creation request processed successfully");

       // return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}