package ru.mirea.Блок_практик_5.task24.opt1;

public class Complex {
    private int real;
    private int image;

    public Complex() {
    }

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    @Override
    public String toString() {
        return real + (image >= 0 ? " + " : " - ") + Math.abs(image) + "i";
    }
}