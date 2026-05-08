
package org.example.mealapp.service;

import org.example.mealapp.entity.Cart;
import org.example.mealapp.entity.CartItem;
import org.example.mealapp.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public Optional<Cart> getCartByUser(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    public Cart addItemToCart(Long userId, CartItem newItem) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Cart c = new Cart();
                    c.setUserId(userId);
                    c.setItems(new ArrayList<>());
                    return cartRepository.save(c);
                });

        newItem.setCart(cart);
        cart.getItems().add(newItem);
        return cartRepository.save(cart);
    }

    public void clearCart(Long userId) {
        cartRepository.deleteByUserId(userId);
    }
}