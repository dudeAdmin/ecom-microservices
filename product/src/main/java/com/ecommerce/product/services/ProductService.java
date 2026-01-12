package com.ecommerce.product.services;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.models.Product;
import com.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository productRepository;
	
	public ProductResponse createProduct(ProductRequest productRequest) {
		Product product = new Product();
		updateProductFromRequest(product, productRequest);
		Product savedProduct = productRepository.save(product);
		return mapToProductResponse(savedProduct);
	}
	
	public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
		updateProductFromRequest(product, productRequest);
		Product updatedProduct = productRepository.save(product);
		return Optional.of(mapToProductResponse(updatedProduct));
	}
	
	public List<ProductResponse> getAllProducts() {
		return productRepository.findByActiveTrue().stream()
				.map(this::mapToProductResponse)
				.toList();
	}
	
	public boolean deleteProduct(Long id) {
		Optional<Product> productOpt = productRepository.findById(id);
		if (productOpt.isPresent()) {
			Product product = productOpt.get();
			product.setActive(false);
			productRepository.save(product);
			return true;
		}
		return false;
	}
	
	public List<ProductResponse> searchProduct(String keywords) {
		return productRepository.searchProducts(keywords).stream().map(this::mapToProductResponse).toList();
	}
	
	
	private Product updateProductFromRequest(Product product, ProductRequest productRequest) {
		product.setName(productRequest.getName());
		product.setDescription(productRequest.getDescription());
		product.setPrice(productRequest.getPrice());
		product.setStockQuantity(productRequest.getStockQuantity());
		product.setCategory(productRequest.getCategory());
        product.setImageUrl(productRequest.getImageUrl());
		return product;
	}
	
	private ProductResponse mapToProductResponse(Product product) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setActive(product.getActive());
        productResponse.setPrice(product.getPrice());
        productResponse.setStockQuantity(product.getStockQuantity());
        productResponse.setCategory(product.getCategory());
        productResponse.setImageUrl(product.getImageUrl());
        return productResponse;
	}

}
