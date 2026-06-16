package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.CartItem;
import com.example.demo.model.Product;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Transactional // Ensures the entire checkout succeeds, or rolls back if an error occurs
    public String checkout() {
        List<CartItem> cartItems = cartRepository.findAll();
        if (cartItems.isEmpty()) {
            return "Your cart is empty!";
        }

        double totalCost = 0;

        // Loop through everything in the cart to check stock and calculate the total
        for (CartItem item : cartItems) {
            Product product = item.getProduct();
            
            if (product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("Not enough stock for: " + product.getName());
            }

            // Deduct inventory stock
            product.setQuantity(product.getQuantity() - item.getQuantity());
            productRepository.save(product);

            // Add to total bill
            totalCost += product.getPrice() * item.getQuantity();
        }

        // Clear the cart after a successful purchase
        cartRepository.deleteAll();

        return "Checkout successful! Total amount paid: ₹" + totalCost;
    }
}