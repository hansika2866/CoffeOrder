package com.example.coffeeOrder;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Coffee")
public class coffeeController {

    private final coffeeService service;

    public coffeeController(coffeeService service){
        this.service = service;
    }

    @PostMapping
    public coffee orderCoffee(@RequestBody coffee order){
        return service.orderCoffee(order);
    }

    @GetMapping
    public List<coffee> getOrders(){
        return service.getOrders();
    }

    @DeleteMapping
    public String clearOrders(){
        return service.clearOrders();
    }
}