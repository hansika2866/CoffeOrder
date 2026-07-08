package com.example.coffeeOrder;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class coffeeService {

    private List<coffee> orders = new ArrayList<>();
    private int nextId = 1;

    public coffee orderCoffee(coffee order) {

        order.setCustomerId(nextId++);
        orders.add(order);

        return order;
    }

    public List<coffee> getOrders() {
        return orders;
    }

    public String clearOrders() {
        orders.clear();
        return "All orders have been cleared!";
    }
}