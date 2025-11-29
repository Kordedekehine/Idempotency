package com.retry.Idempotency.dtos;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderResponseDto {

    private BigDecimal amount;
    private Long quantity;
    private String currency;
    private String name;
    private String successUrl;
    private String cancelUrl;
}
