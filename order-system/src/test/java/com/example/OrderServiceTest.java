package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {

    OrderService service = new OrderService();

    @Test
    void validOrder_regularCustomer() {
        double result = service.calculateTotal(100, "REGULAR", false);
        assertEquals(120, result);
    }

    @Test
    void validOrder_vipCustomer() {
        double result = service.calculateTotal(100, "VIP", false);
        assertEquals(100 * 0.8 + 20, result, 0.001);
    }

    @Test
    void validOrder_loyalCustomer() {
        double result = service.calculateTotal(100, "LOYAL", false);
        assertEquals(100 * 0.9 + 20, result, 0.001);
    }

    @Test
    void vipWithCoupon() {
        double result = service.calculateTotal(200, "VIP", true);
        assertEquals(200 * 0.75 + 20, result, 0.001);
    }

    @Test
    void loyalWithCoupon() {
        double result = service.calculateTotal(200, "LOYAL", true);
        assertEquals(200 * 0.85 + 20, result, 0.001);
    }

    @Test
    void freeShipping() {
        double result = service.calculateTotal(600, "REGULAR", false);
        assertEquals(600, result);
    }

    @Test
    void exactly500_shippingBoundary() {
        double result = service.calculateTotal(500, "REGULAR", false);
        assertEquals(520, result);
    }

    @Test
    void boundary_zeroAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.calculateTotal(0, "VIP", false);
        });
    }

    @Test
    void negativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.calculateTotal(-10, "VIP", false);
        });
    }
}