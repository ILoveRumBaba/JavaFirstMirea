package ru.mirea.Блок_практик_5.task24.opt2;

public class FunctionalChair implements Chair {
    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public String toString() {
        return "Многофункциональный стул";
    }
}
