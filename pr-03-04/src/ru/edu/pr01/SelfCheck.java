package ru.edu.pr01;

public class SelfCheck {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError("Нарушен ожидаемый результат.");
    }

    private static void reject(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Ожидалось отклонение операции.");
        } catch (IllegalArgumentException | IllegalStateException expected) {
            // Ожидаемая ошибка входных данных или доменного состояния.
        }
    }

    public static void main(String[] args) throws Exception {
        double total = OrderCalculator.calculateTotal(2, 100, 10, 20);
        check(total == 216);
        check(OrderCalculator.calculateTotal(1, .10, 0, 20) == .12);
        check(OrderCalculator.isValid(10_000, 5_000_000, 15));
        check(!OrderCalculator.isValid(1, 100, 15.01));
        check(!OrderCalculator.isValid(10_001, 10, 0));
        check(!OrderCalculator.isValid(1, Double.NaN, 0));
        reject(() -> OrderCalculator.calculateTotal(1, 100, 31, 20));
        System.out.println("200,00 − 10% + НДС 20% = " + total + " руб.");
        System.out.println("PASS");
    }
}
