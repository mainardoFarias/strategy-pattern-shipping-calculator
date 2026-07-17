package com.shipping.legacy;

public class ShippingCalculatorLegacy {

    public double calculateShippingCost(String provider, double weight) {
        if (provider.equalsIgnoreCase("Correios")) {
            double baseRateFee = 0.20;
            double surcharges_fee = 20;
            return weight * baseRateFee + surcharges_fee;
        } else if (provider.equalsIgnoreCase("Jadlog")) {
            double baseRateFee = 0.30;
            double surcharges_fee = 30;
            return weight * baseRateFee + surcharges_fee;
        } else if (provider.equalsIgnoreCase("Loggi")) {
            double baseRateFee = 0.31;
            double surcharges_fee = 30;
            return weight * baseRateFee + surcharges_fee;
        } else {
            throw new IllegalArgumentException("Unknow shipping provider");
        }
    }
}
