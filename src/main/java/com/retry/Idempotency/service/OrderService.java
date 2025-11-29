package com.retry.Idempotency.service;

import com.retry.Idempotency.dtos.CreateOrderRequestDto;
import com.retry.Idempotency.dtos.OrderResponseDto;

public interface OrderService {

    OrderResponseDto createOrder(CreateOrderRequestDto requestDto);
}
