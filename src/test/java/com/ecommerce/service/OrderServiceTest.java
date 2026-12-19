package com.ecommerce.service;

import com.ecommerce.dto.PlaceOrderRequest;
import com.ecommerce.entity.*;
import com.ecommerce.repository.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    private final CustomerOrderRepository orders = mock(CustomerOrderRepository.class);
    private final UserRepository users = mock(UserRepository.class);
    private final ProductRepository products = mock(ProductRepository.class);
    private final OrderService service = new OrderService(orders, users, products);

    private PlaceOrderRequest request(int quantity) {
        User user = new User();
        when(users.findById(1L)).thenReturn(Optional.of(user));
        PlaceOrderRequest.Item item = new PlaceOrderRequest.Item();
        item.setProductId(2L);
        item.setQuantity(quantity);
        PlaceOrderRequest request = new PlaceOrderRequest();
        request.setUserId(1L);
        request.setItems(List.of(item));
        return request;
    }

    private Product stock() {
        Product product = new Product();
        product.setName("Demo item");
        product.setPrice(12.50);
        product.setQuantity(5);
        when(products.findById(2L)).thenReturn(Optional.of(product));
        return product;
    }

    @Test void savesCorrectTotalAndReducesStock() {
        Product product = stock();
        when(orders.save(any(CustomerOrder.class))).thenAnswer(invocation -> invocation.getArgument(0));
        CustomerOrder order = service.placeOrder(request(2));
        assertEquals(25.0, order.getTotal(), 0.001);
        assertEquals(3, product.getQuantity());
        assertEquals(2, order.getItems().get(0).getQuantity());
    }

    @Test void insufficientStockRejected() {
        Product product = stock();
        assertThrows(IllegalArgumentException.class, () -> service.placeOrder(request(6)));
        assertEquals(5, product.getQuantity());
        verify(orders, never()).save(any(CustomerOrder.class));
    }
}
