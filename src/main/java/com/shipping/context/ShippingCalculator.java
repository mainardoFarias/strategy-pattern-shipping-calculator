package com.shipping.context;

import com.shipping.strategy.ShippingStrategy;

public class ShippingCalculator {
    private ShippingStrategy shippingStrategy;

    public void setShippingStrategy(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    public double calculateCost(double weigh) {
        return shippingStrategy.calculate(weigh);
    }
}
