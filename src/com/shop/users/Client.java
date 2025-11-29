package com.shop.users;

public class Client extends User {

    private int loyaltyPoints = 0;

    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
    }

    public void viewOrderHistory() {}

    @Override
    public void register() {}

    @Override
    public void login() {}
}

