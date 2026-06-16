package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; // <-- Add this import
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.CartItem;
import com.example.demo.model.Product;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderService orderService; // <-- Inject the service

    @GetMapping
    public List<CartItem> getCartItems() {
        return cartRepository.findAll();
    }

    @PostMapping("/add")
    public CartItem addToCart(@RequestParam Long productId, @RequestParam int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem cartItem = new CartItem(product, quantity);
        return cartRepository.save(cartItem);
    }

    // 3. New Checkout Endpoint (http://localhost:8080/api/cart/checkout)
    @PostMapping("/checkout")
    public String checkout() {
        return orderService.checkout();
    }

    @DeleteMapping("/clear")
    public String clearCart() {
        cartRepository.deleteAll();
        return "Cart cleared successfully!";
    }
}