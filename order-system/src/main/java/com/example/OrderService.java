package com.example;

public class OrderService {

    public double calculateTotal(double amount, String customerType, boolean hasCoupon) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        double discount = 0;

        if (customerType.equals("VIP")) {
            discount += 0.2;
        } else if (customerType.equals("LOYAL")) {
            discount += 0.1;
        }

        if (hasCoupon) {
            discount += 0.05;
        }

        double finalAmount = amount - (amount * discount);

        if (finalAmount > 500) {
            return finalAmount;
        } else {
            return finalAmount + 20;
        }
    }
}
