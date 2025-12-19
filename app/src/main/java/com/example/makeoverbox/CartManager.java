package com.example.makeoverbox;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<CartItem> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addItem(CartItem item) {
        // Check if item already exists in cart
        for (CartItem cartItem : cartItems) {
            if (cartItem.getName().equals(item.getName())) {
                // Item already exists, we could increase quantity here if needed
                return;
            }
        }
        // Add new item to cart
        cartItems.add(item);
    }

    public void removeItem(CartItem item) {
        cartItems.remove(item);
    }

    public List<CartItem> getCartItems() {
        return new ArrayList<>(cartItems); // Return a copy to prevent external modification
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public void clearCart() {
        cartItems.clear();
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartItems) {
            try {
                // Extract numeric value from price string (e.g., "₹699" -> 699)
                String priceStr = item.getPrice().replaceAll("[^\\d.]", "");
                if (!priceStr.isEmpty()) {
                    total += Double.parseDouble(priceStr);
                }
            } catch (NumberFormatException e) {
                // Handle invalid price format
            }
        }
        return total;
    }
}