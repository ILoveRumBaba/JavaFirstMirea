package ru.mirea.Блок_практик_5.task24.opt2;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул творит магию");
    }

    @Override
    public String toString() {
        return "Магический стул";
    }
}
