package com.shop.factory;

import com.shop.products.Product;

public class ProductFactory {

    public Product createProduct(String name, double price) {
        Product p = new Product();
        p.setTitle(name);
        p.setPrice(price);
        return p;
    }
}

