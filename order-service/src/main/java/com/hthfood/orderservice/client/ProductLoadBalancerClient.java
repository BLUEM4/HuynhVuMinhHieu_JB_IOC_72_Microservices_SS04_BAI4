package com.hthfood.orderservice.client;

import com.hthfood.orderservice.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class ProductLoadBalancerClient {

    private static final String PRODUCT_SERVICE_BASE_URL = "http://product-service";

    private final RestTemplate loadBalancedRestTemplate;

    public ProductDto getProductById(Long productId) {
        String targetUrl = PRODUCT_SERVICE_BASE_URL + "/api/products/" + productId;
        return loadBalancedRestTemplate.getForObject(targetUrl, ProductDto.class);
    }
}
