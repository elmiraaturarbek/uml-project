package com.shop.users;

public abstract class User {
    protected int id;
    protected String name;
    protected String email;
    protected String phone;
    protected String address;
    protected String role;

    public abstract void register();
    public abstract void login();

    public void updateData() {
        // logic
    }
}

