package com.shipping.strategy.impl;

import com.shipping.strategy.DefaultShipping;
import com.shipping.strategy.ShippingStrategy;

public class JadlogShipping extends DefaultShipping implements ShippingStrategy {

    private final double shippingZoneFee;

    public JadlogShipping(double baseRateFee, double surchargesFee, double shippingZoneFee) {
        super(baseRateFee, surchargesFee);
        this.shippingZoneFee = shippingZoneFee;
    }

    @Override
    public double calculate(double weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        return (weight * baseRateFee) + surchargesFee + shippingZoneFee;
    }
}
