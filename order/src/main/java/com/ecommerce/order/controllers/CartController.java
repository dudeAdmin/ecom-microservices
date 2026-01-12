package com.ecommerce.order.controllers;

import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.model.CartItem;
import com.ecommerce.order.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/cart")
public class CartController {
	
	private final CartService cartService;
	
	@PostMapping
	public ResponseEntity<String> addToCart(@RequestHeader("X-User-Id") String userId, 
			@RequestBody CartItemRequest cartItemRequest) {
		if (cartService.addToCart(userId, cartItemRequest)) {
			return ResponseEntity.status(HttpStatus.CREATED).build();
		} else {
			return ResponseEntity.badRequest().body("Product out of stock or User not found or Product not found.");
		}
	}
	
	@DeleteMapping("/items/{productId}")
	public ResponseEntity<Void> removeFromCart(@RequestHeader("X-User-Id") String userId, 
            @PathVariable String productId) {
        boolean deleted = cartService.deleteItemFromCart(userId, productId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}
	
	@GetMapping
	public ResponseEntity<List<CartItem>> viewCart(@RequestHeader("X-User-Id") String userId) {
		List<CartItem> cartItems = cartService.getCartItemsByUserId(userId);
		if (cartItems != null) {
			return ResponseEntity.ok(cartItems);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
