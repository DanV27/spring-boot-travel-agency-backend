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
import java.math.BigDecimal;


@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CustomerRepository customerRepository;

    public CheckoutServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Customer customer = purchase.getCustomer();
        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        cart.setId(null);
        for (CartItem item : cartItems) {
            item.setId(null);
        }

        // defaults required by validation / DB
        if (cart.getPartySize() < 1) {
            cart.setPartySize(1);
        }

        if (cart.getPackagePrice() == null) {
            BigDecimal total = BigDecimal.ZERO;
            for (CartItem item : cartItems) {
                if (item.getVacation() != null && item.getVacation().getTravelPrice() != null) {
                    total = total.add(item.getVacation().getTravelPrice());
                }
            }
            cart.setPackagePrice(total);
        }

        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        cart.setStatus(StatusType.ordered);

        cart.setCustomer(customer);

        for (CartItem item : cartItems) {
            item.setCart(cart);
        }
        cart.setCartItems(cartItems);

        customer.add(cart);
        customerRepository.save(customer);

        return new PurchaseResponse(orderTrackingNumber);
    }


    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}

