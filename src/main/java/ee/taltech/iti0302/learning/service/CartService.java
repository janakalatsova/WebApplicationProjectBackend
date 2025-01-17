package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.entity.Cart;
import ee.taltech.iti0302.learning.repository.CartRepository;
import org.springframework.stereotype.Service;


@Service
public class CartService {
    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public Cart getActiveCart(Long userId) {
        return cartRepository.findByUserIdAndStatus(userId, "active")
                .orElseThrow(RuntimeException::new);
    }
}


