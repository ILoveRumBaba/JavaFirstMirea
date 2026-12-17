package ru.mirea.Блок_практик_7.task31;

public class Proc {
    int key;
    String name;
    double clock;
    int cache;
    double bus;
    int specInt;
    int specFp;

    public Proc(int key, String name, double clock, int cache, double bus, int specInt, int specFp) {
        this.key = key;
        this.name = name;
        this.clock = clock;
        this.cache = cache;
        this.bus = bus;
        this.specInt = specInt;
        this.specFp = specFp;
    }

    public String toLine() {
        return key + ", " + name + ", " + clock + ", " + cache + ", " + bus + ", " + specInt + ", " + specFp;
    }
}