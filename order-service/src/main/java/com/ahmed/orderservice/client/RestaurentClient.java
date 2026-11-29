package com.ahmed.orderservice.client;

import com.ahmed.orderservice.common.dto.ApiResponse;
import com.ahmed.orderservice.common.exception.ResourceNotFoundException;
import com.ahmed.orderservice.common.exception.ServiceUnavailableException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

/**
 * A client for interacting with the restaurant service.
 */
@Component
@RequiredArgsConstructor
public class RestaurentClient {
    private final RestClient restClient;
    public MenuItemResponse getMenuItem(Long id) {
        try {
            ApiResponse<MenuItemResponse> response = restClient.get()
                    .uri("/menu-items/{id}", id)
                    .retrieve()
                    .body(new ParameterizedTypeReference<ApiResponse<MenuItemResponse>>() {});
            if (response == null || response.data() == null) {
                throw new IllegalStateException("Empty response from Restaurant Service");
            }

            return response.data();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResourceNotFoundException("Menu item", id);
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("Error fetching menu item: " + e.getMessage(), e);
        }  catch (ResourceAccessException | HttpServerErrorException | IllegalStateException e) {
            throw new ServiceUnavailableException("Restaurant Service is unavailable", e);
        }
    }


}
