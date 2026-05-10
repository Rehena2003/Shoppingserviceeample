package com.nms.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.nms.entity.Shopping;

@RestController
@RequestMapping("/cart")
public class ShoppingController {

	private List<Shopping> cart = new ArrayList<>();
    private RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable int id) {

        String url = "http://localhost:8900/products/" + id;

        Shopping shopping = restTemplate.getForObject(url, Shopping.class);

        cart.add(shopping);

        return shopping.getName() + " added to cart";
    }

    @GetMapping
    public List<Shopping> viewCart() {
        return cart;
    }

    @GetMapping("/bill")
    public String bill() {
        double total = 0;

        for (Shopping p : cart) {
            total = total + p.getPrice();
        }

        return "Total bill amount is ₹" + total;
    }

    @DeleteMapping("/clear")
    public String clearCart() {
        cart.clear();
        return "Cart cleared";
    }
}