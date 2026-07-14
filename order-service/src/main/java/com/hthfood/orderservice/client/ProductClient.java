package com.hthfood.orderservice.client;

import com.hthfood.orderservice.dto.ProductDto;
import com.hthfood.orderservice.exception.ServiceUnavailableException;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private static final String SERVICE_ID = "product-service";

    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    public ProductDto getProductById(Long productId) {

        List<ServiceInstance> instances = discoveryClient.getInstances(SERVICE_ID);

        if (instances == null || instances.isEmpty()) {
            throw new ServiceUnavailableException(
                    "PRODUCT-SERVICE hien khong kha dung (khong tim thay instance nao)");
        }

        ServiceInstance productInstance = instances.get(0);

        String baseUrl = productInstance.getUri().toString();

        String targetUrl = baseUrl + "/api/products/" + productId;

        return restClient.get()
                .uri(targetUrl)
                .retrieve()
                .body(ProductDto.class);
    }
}
