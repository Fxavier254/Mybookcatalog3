package com.example.mybookcatalog;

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

    public void addToCart(Book book) {
        for (CartItem item : cartItems) {
            if (item.getBook().getTitle().equals(book.getTitle())) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }
        cartItems.add(new CartItem(book, 1));
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void removeFromCart(CartItem item) {
        cartItems.remove(item);
    }

    public int getSubtotal() {
        int subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getTotalPrice();
        }
        return subtotal;
    }

    public void clearCart() {
        cartItems.clear();
    }
}
