package com.retry.Idempotency.util;

import com.retry.Idempotency.dtos.CreateOrderRequestDto;
import com.retry.Idempotency.model.IdempotencyKey;
import com.retry.Idempotency.model.Order;

public class BaseUtil {

    public static IdempotencyKey buildKeyRequest(IdempotencyKey idempotencyKey){
        IdempotencyKey newKey = new IdempotencyKey();
        newKey.setId(idempotencyKey.getId());
        newKey.setUserId(idempotencyKey.getUserId());
        return newKey;
    }

    public static Order buildOrderRequest(CreateOrderRequestDto orderRequestDto){
        Order newOrder = new Order();
        newOrder.setAmount(orderRequestDto.getAmount());
        newOrder.setCurrency(orderRequestDto.getCurrency());
        newOrder.setName(orderRequestDto.getName());
        newOrder.setPhone(orderRequestDto.getPhone());
        newOrder.setAddress(orderRequestDto.getAddress());
        newOrder.setEmail(orderRequestDto.getEmail());
        newOrder.setCity(orderRequestDto.getCity());
        newOrder.setAddress(orderRequestDto.getAddress());
        return newOrder;

    }

}
