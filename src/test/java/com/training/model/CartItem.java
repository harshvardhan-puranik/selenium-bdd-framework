package com.training.model;

public class CartItem {
    private final String item;
    private final int quantity;

    public CartItem(String item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public String getItem() { return item; }
    public int getQuantity() { return quantity; }
}
