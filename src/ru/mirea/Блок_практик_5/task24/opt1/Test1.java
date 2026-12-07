package ru.mirea.Блок_практик_5.task24.opt1;

public class Test1 {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex c1 = factory.createComplex();
        Complex c2 = factory.createComplex(3, -5);
        System.out.println(c1);
        System.out.println(c2);
    }
}
