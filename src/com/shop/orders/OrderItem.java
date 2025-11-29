package com.shop.orders;

import com.shop.products.Product;

public class OrderItem {

    private int quantity;
    private Product product;

    public double totalPrice() {
        return quantity * product.getPrice();
    }
}

