package com.shipping;

import com.shipping.context.ShippingCalculator;
import com.shipping.legacy.ShippingCalculatorLegacy;
import com.shipping.strategy.impl.CorreiosShipping;
import com.shipping.strategy.impl.JadlogShipping;
import com.shipping.strategy.impl.LoggiShipping;

public class App {
    public static void main(String[] args) {

        // FIXME: Implementação da calculadora de frete sem o uso do Strategy Pattern
//        ShippingCalculatorLegacy calculatorLegacy = new ShippingCalculatorLegacy();
//        double cost1 = calculatorLegacy.calculateShippingCost("Correios", 10);
//        double cost2 = calculatorLegacy.calculateShippingCost("Jadlog", 10);
//        double cost3 = calculatorLegacy.calculateShippingCost("Loggi", 10);
//
//        System.out.println(" = Valor do frete =");
//        System.out.printf("> Correios: R$%.2f\n", cost1);
//        System.out.printf("> Jadlog: R$%.2f\n", cost2);
//        System.out.printf("> Loggi: R$%.2f\n", cost3);


        // Implementação da calculadora usando o pradrão Strategy e seguindo princípios de POO
        CorreiosShipping correiosShipping = new CorreiosShipping(0.30, 25);
        JadlogShipping jadlogShipping = new JadlogShipping(0.40, 30, 10);
        LoggiShipping loggiShipping = new LoggiShipping(0.40, 30, 15);
        ShippingCalculator calculator = new ShippingCalculator();

        System.out.println(" = Valor do frete =");
        calculator.setShippingStrategy(correiosShipping);
        double cost1 = calculator.calculateCost(10);
        System.out.printf("> Correios: R$%.2f\n", cost1);

        calculator.setShippingStrategy(jadlogShipping);
        double cost2 = calculator.calculateCost(10);
        System.out.printf("> Jadlog: R$%.2f\n", cost2);

        calculator.setShippingStrategy(loggiShipping);
        double cost3 = calculator.calculateCost(10);
        System.out.printf("> Loggi: R$%.2f\n", cost3);

    }
}