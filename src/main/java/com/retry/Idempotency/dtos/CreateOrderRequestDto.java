package com.retry.Idempotency.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateOrderRequestDto {

   private BigDecimal amount;
   private Long quantity;
   private String currency;
   @NotBlank(message = "Customer name cannot be null")
   private String name;
   @NotBlank(message = "Customer Phone no cannot be null")
   private String phone;
   @NotBlank(message = "Customer mail cannot be null")
   private String email;
   private String address;
   private String city;
   private String successUrl;
   private String cancelUrl;
}
