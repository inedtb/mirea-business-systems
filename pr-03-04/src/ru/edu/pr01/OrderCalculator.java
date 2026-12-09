package ru.edu.pr01;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

public class OrderCalculator {
    public static boolean isValid(int quantity, double unitPrice, double discountPercent) {
        return quantity > 0 && quantity <= 10_000 && unitPrice > 0 && unitPrice <= 5_000_000
            && discountPercent >= 0 && discountPercent <= 15;
    }

    public static double calculateBase(int quantity, double unitPrice) {
        return BigDecimal.valueOf(unitPrice).multiply(BigDecimal.valueOf(quantity)).doubleValue();
    }

    public static double applyDiscount(double base, double discountPercent) {
        return BigDecimal.valueOf(base).multiply(BigDecimal.ONE.subtract(
            BigDecimal.valueOf(discountPercent).movePointLeft(2))).doubleValue();
    }

    public static double calculateVat(double discounted, double vatPercent) {
        return BigDecimal.valueOf(discounted).multiply(
            BigDecimal.valueOf(vatPercent).movePointLeft(2)).doubleValue();
    }

    public static double calculateTotal(int quantity, double unitPrice, double discountPercent, double vatPercent) {
        if (!isValid(quantity,unitPrice,discountPercent) || !Double.isFinite(vatPercent)
                || vatPercent < 0 || vatPercent > 100) {
            throw new IllegalArgumentException("Проверьте количество, цену и ставки скидки и НДС.");
        }
        double discounted = applyDiscount(calculateBase(quantity,unitPrice),discountPercent);
        return BigDecimal.valueOf(discounted).add(BigDecimal.valueOf(calculateVat(discounted,vatPercent)))
            .setScale(2,RoundingMode.HALF_UP).doubleValue();
    }

    public static void main(String[] args) {
        if (args.length != 4) {
            System.err.println("Укажите количество, цену, процент скидки и процент НДС.");
            return;
        }
        try {
            double total = calculateTotal(Integer.parseInt(args[0]), Double.parseDouble(args[1]),
                Double.parseDouble(args[2]), Double.parseDouble(args[3]));
            System.out.printf(Locale.forLanguageTag("ru-RU"), "Итого: %.2f ₽%n", total);
        } catch (IllegalArgumentException error) {
            System.err.println("Ошибка: " + error.getMessage());
        }
    }
}
