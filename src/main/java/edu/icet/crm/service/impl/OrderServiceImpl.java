package edu.icet.crm.service.impl;

import edu.icet.crm.dto.Order;
import edu.icet.crm.entity.OrderEntity;
import edu.icet.crm.repository.OrderRepository;
import edu.icet.crm.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    final OrderRepository repository;
    final ModelMapper mapper;

    @Override
    public void addOrder(Order order) {
        log.info(order.toString());
        repository.save(mapper.map(order, OrderEntity.class));
    }
}
