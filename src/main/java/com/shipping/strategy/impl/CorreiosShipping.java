package com.shipping.strategy.impl;

import com.shipping.strategy.DefaultShipping;
import com.shipping.strategy.ShippingStrategy;

public class CorreiosShipping extends DefaultShipping implements ShippingStrategy {

    public CorreiosShipping(double baseRateFee, double surchargesFee) {
        super(baseRateFee, surchargesFee);
    }

    @Override
    public double calculate(double weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        return (weight * baseRateFee) + surchargesFee;
    }
}
