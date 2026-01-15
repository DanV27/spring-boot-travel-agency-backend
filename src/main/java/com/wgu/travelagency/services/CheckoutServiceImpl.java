package com.wgu.travelagency.services;

import com.wgu.travelagency.dao.CustomerRepository;
import com.wgu.travelagency.entities.Cart;
import com.wgu.travelagency.entities.CartItem;
import com.wgu.travelagency.entities.Customer;
import com.wgu.travelagency.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CustomerRepository customerRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        // unpack
        Customer customer = purchase.getCustomer();
        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        // tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // status (UML enum: pending/ordered/cancelled)
        cart.setStatus(StatusType.ordered);

        // link cart <-> customer
        cart.setCustomer(customer);

        // link cartItems <-> cart
        for (CartItem item : cartItems) {
            item.setCart(cart);
        }
        cart.setCartItems(cartItems);

        // IMPORTANT:
        // Save via Customer so cascades persist Cart + CartItems (assuming your entity cascades are set).
        // If you have a helper like customer.add(cart), use it (recommended).
        customer.getCarts().add(cart);

        customerRepository.save(customer);

        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}

