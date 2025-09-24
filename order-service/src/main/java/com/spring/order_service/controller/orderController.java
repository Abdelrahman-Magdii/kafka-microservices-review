package com.spring.order_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.order_service.service.ProducerService;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class orderController {

    @Autowired
    private ProducerService producerService;

    @GetMapping("create/order")
    public Map<String, Integer> create(@RequestParam String name, @RequestParam Integer price) {

        Map<String, Integer> order = new HashMap<>();
        order.put(name, price);

        return producerService.sendMessage(order);
    }

}
