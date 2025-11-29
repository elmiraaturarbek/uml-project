package com.shop.orders;

import com.shop.users.Client;
import com.shop.delivery.Delivery;
import java.util.List;

public class Order {
    private int id;
    private String status;
    private Client client;
    private List<OrderItem> items;
    private Delivery delivery;

    public void place() {}
    public void cancel() {}
    public void pay() {}
}

