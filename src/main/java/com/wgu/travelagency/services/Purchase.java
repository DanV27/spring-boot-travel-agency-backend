package com.wgu.travelagency.services;

import com.wgu.travelagency.entities.Cart;
import com.wgu.travelagency.entities.CartItem;
import com.wgu.travelagency.entities.Customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;


import java.util.Set;

public class Purchase {

    @Valid
    @NotNull
    private Customer customer;
    @Valid
    @NotNull
    private Cart cart;
    @NotNull
    private Set<CartItem> cartItems;

    public Purchase() {}

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }
}




