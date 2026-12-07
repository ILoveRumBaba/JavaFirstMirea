package ru.mirea.Блок_практик_5.task24.opt2;

public class Test2 {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        VictorianChair victorian = factory.createVictorianChair();
        MagicChair magic = factory.createMagicChair();
        FunctionalChair functional = factory.createFunctionalChair();

        System.out.println("Возраст: " + victorian.getAge());
        magic.doMagic();
        System.out.println("Сумма: " + functional.sum(4, 7));

        Client client = new Client();
        client.setChair(victorian);
        client.sit();
        client.sit(magic);
        client.sit(functional);
    }
}
