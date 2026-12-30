package com.app.ecom.product;

import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<ProductResponse> fetchAllProducts(Boolean active) {
        List<Product> products = (active == null) ?
                productRepository.findAll() : productRepository.findByActive(active);
        return products.stream()
                .map(this::mapToProductResponse)
                .toList();
    }

    private Product findProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public ProductResponse fetchProduct(Long id) {
        return mapToProductResponse(findProductOrThrow(id));
    }

    public ProductResponse addProduct(ProductRequest request) {
        Product product = new Product();
        applyRequest(product, request);
        return mapToProductResponse(productRepository.save(product));
    }
//Converting an Entity to a DTO using a method reference
    public List<ProductResponse> searchProducts(String keyword) {
    return productRepository.searchProducts(keyword)
            .stream()
            .map(this::mapToProductResponse)
            .collect(Collectors.toList());
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = findProductOrThrow(id);
        applyRequest(product, request);
        return mapToProductResponse(productRepository.save(product));
    }

    private void applyRequest(Product product, ProductRequest request) {
        product.setName(request.getName());
        product.setProdDesc(request.getProdDesc());
        product.setProdStock(request.getProdStock());
        product.setCategory(request.getCategory());
        product.setImageUrl(request.getImageUrl());
        product.setPrice(request.getPrice());
        if (request.getInStock() != null) {
            product.setInStock(request.getInStock());
        }
    }

    private ProductResponse mapToProductResponse(Product product) {
        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setProdDesc(product.getProdDesc());
        response.setProdStock(product.getProdStock());
        response.setCategory(product.getCategory());
        response.setImageUrl(product.getImageUrl());
        response.setPrice(product.getPrice());
        response.setInStock(product.isInStock());
        return response;
    }

    public boolean deleteProduct(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isEmpty()) {
            return false;
        }
        product.get().setActive(false);
        productRepository.save(product.get());
        return true;
    }

}
