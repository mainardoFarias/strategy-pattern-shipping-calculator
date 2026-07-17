package com.shipping;

import com.shipping.legacy.ShippingCalculatorLegacy;

public class App {
    public static void main(String[] args) {

        ShippingCalculatorLegacy calculatorLegacy = new ShippingCalculatorLegacy();
        double cost1 = calculatorLegacy.calculateShippingCost("Correios", 10);
        double cost2 = calculatorLegacy.calculateShippingCost("Jadlog", 10);
        double cost3 = calculatorLegacy.calculateShippingCost("Loggi", 10);

        System.out.println(" = Valor do frete =");
        System.out.printf("> Correios: R$%.2f\n", cost1);
        System.out.printf("> Jadlog: R$%.2f\n", cost2);
        System.out.printf("> Loggi: R$%.2f\n", cost3);

    }
}