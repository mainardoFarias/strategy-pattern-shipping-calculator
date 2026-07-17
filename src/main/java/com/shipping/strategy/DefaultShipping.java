package com.shipping.strategy;

public abstract class DefaultShipping {

    protected final double baseRateFee;
    protected final double surchargesFee;

    public DefaultShipping(double baseRateFee, double surchargesFee) {
        this.baseRateFee = baseRateFee;
        this.surchargesFee = surchargesFee;
    }
}
