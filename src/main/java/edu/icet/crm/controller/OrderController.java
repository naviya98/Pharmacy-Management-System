package edu.icet.crm.controller;

import edu.icet.crm.dto.Order;
import edu.icet.crm.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor

public class OrderController {

    final OrderService orderService;

    @PostMapping("/add-order")
    @ResponseStatus(HttpStatus.CREATED)
    public void addOrder(@RequestBody Order order){
        orderService.addOrder(order);
    }
}
