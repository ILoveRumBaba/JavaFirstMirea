package ru.mirea.Блок_практик_5.task22;
public class RpnModel {
    private final int maxSize;

    public RpnModel() {
        this(100);
    }

    public RpnModel(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Размер стека должен быть больше нуля");
        }
        this.maxSize = maxSize;
    }

    public double eval(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Выражение не может быть пустым");
        }

        MyStack<Double> stack = new MyStack<>(maxSize);
        String[] tokens = expr.trim().split("\\s+");

        for (String token : tokens) {
            if (isOp(token)) {
                double b = stack.pop();
                double a = stack.pop();
                stack.push(calc(a, b, token));
            } else {
                stack.push(parse(token));
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Некорректное выражение: лишние операнды");
        }

        return stack.pop();
    }

    private boolean isOp(String s) {
        return "+".equals(s) || "-".equals(s) || "*".equals(s) || "/".equals(s);
    }

    private double parse(String s) {
        try {
            double val = Double.parseDouble(s);
            if (Double.isNaN(val) || Double.isInfinite(val)) {
                throw new IllegalArgumentException("Недопустимое число: " + s);
            }
            return val;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неизвестный символ: " + s);
        }
    }

    private double calc(double a, double b, String op) {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0.0) {
                    throw new ArithmeticException("Деление на ноль невозможно");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + op);
        }
    }
}
