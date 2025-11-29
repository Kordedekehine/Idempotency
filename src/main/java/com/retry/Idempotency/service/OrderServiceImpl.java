package com.retry.Idempotency.service;

import com.retry.Idempotency.dtos.CreateOrderRequestDto;
import com.retry.Idempotency.dtos.OrderResponseDto;
import com.retry.Idempotency.model.Order;
import com.retry.Idempotency.repository.OrderRepository;
import com.retry.Idempotency.util.BaseUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public OrderResponseDto createOrder(CreateOrderRequestDto requestDto) {

        Order order = BaseUtil.buildOrderRequest(requestDto);
        var savedOrder = orderRepository.save(order);
        OrderResponseDto orderResponseDto = new OrderResponseDto();
         BeanUtils.copyProperties(savedOrder,orderResponseDto);
         return orderResponseDto;
    }
}
