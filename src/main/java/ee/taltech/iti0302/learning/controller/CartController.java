package ee.taltech.iti0302.learning.controller;

import ee.taltech.iti0302.learning.entity.Cart;
import ee.taltech.iti0302.learning.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/users")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}/cart")
    public ResponseEntity<Cart> getActiveCart(@PathVariable Long userId) {
        Cart activeCart = cartService.getActiveCart(userId);
        if (activeCart == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(activeCart);
    }
}

