package com.ecommerce.order.service;

import com.ecommerce.order.dto.CartItemRequest;
import com.ecommerce.order.model.CartItem;
import com.ecommerce.order.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
	
	private final CartItemRepository cartItemRepository;

	
	public boolean addToCart(String userId, CartItemRequest cartItemRequest) {
//		//Look for product
//		Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProductId());
//		if (productOpt.isEmpty()) {
//			return false;
//		}
//
//		Product product = productOpt.get();
//
//		//Look for user
//		Optional<User> userOpt = userRepository.findById(Long.parseLong(userId));
//		if (userOpt.isEmpty()) {
//			return false;
//		}
//
//		User user = userOpt.get();
		
		CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId, cartItemRequest.getProductId());
		if (existingCartItem != null) {
			// Update existing cart item
			existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequest.getQuantity());
			existingCartItem.setPrice(BigDecimal.valueOf(1000.0)); //TODO
			cartItemRepository.save(existingCartItem);
		} else {
			// Create new cart item
			CartItem newCartItem = new CartItem();
			newCartItem.setUserId(userId);
			newCartItem.setProductId(cartItemRequest.getProductId());
			newCartItem.setQuantity(cartItemRequest.getQuantity());
			newCartItem.setPrice(BigDecimal.valueOf(1000.0)); //TODO
			cartItemRepository.save(newCartItem);
		}
		return true;
	}
	
	public boolean deleteItemFromCart(String userId, String productId) {
		//Look for product
//		Optional<Product> productOpt = productRepository.findById(productId);
//		if (productOpt.isEmpty()) {
//			return false;
//		}
//		Product product = productOpt.get();
//		//Look for user
//		Optional<User> userOpt = userRepository.findById(Long.parseLong(userId));
//		if (userOpt.isEmpty()) {
//			return false;
//		}
//		User user = userOpt.get();
		cartItemRepository.findByUserIdAndProductId(userId, productId);
		cartItemRepository.deleteByUserIdAndProductId(userId, productId);
		
		return true;
	}

	public List<CartItem> getCartItemsByUserId(String userId) {
//		// Look for user
//		Optional<User> userOpt = userRepository.findById(Long.parseLong(userId));
//		if (userOpt.isEmpty()) {
//			return null;
//		}
//		User user = userOpt.get();
		return cartItemRepository.findAllByUserId(userId);
	}

	public void clearCart(String userId) {
//		// Look for user
//		Optional<User> userOpt = userRepository.findById(Long.parseLong(userId));
//		if (userOpt.isEmpty()) {
//			return;
//		}
//		User user = userOpt.get();
		cartItemRepository.deleteAllByUserId(userId);
		
	}
	

}
