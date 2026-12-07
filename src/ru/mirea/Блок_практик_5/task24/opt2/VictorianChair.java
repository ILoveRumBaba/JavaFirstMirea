package ru.mirea.Блок_практик_5.task24.opt2;

public class VictorianChair implements Chair {
    private int age;

    public VictorianChair(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Викторианский стул (возраст: " + age + ")";
    }
}
