package ru.mirea.Блок_практик_6.task27;

public class TabTest {
    public static void main(String[] args) {
        Hashtab tab = new Hashtab();
        tab.hashtabInit();

        tab.hashtabAdd("Ivanov", "521-1001");
        tab.hashtabAdd("Petrov", "521-1002");
        tab.hashtabAdd("Sidorov", "521-1003");
        tab.hashtabAdd("Smirnov", "521-1004");
        tab.hashtabAdd("Kuznetsov", "521-1005");
        tab.hashtabAdd("Popov", "521-1006");
        tab.hashtabAdd("Sokolov", "521-1007");
        tab.hashtabAdd("Lebedev", "521-1008");
        tab.hashtabAdd("Kozlov", "521-1009");
        tab.hashtabAdd("Novikov", "521-1010");

        System.out.println("Поиск Sokolov: " + tab.hashtabLookup("Sokolov"));
        System.out.println("Поиск Volkov: " + tab.hashtabLookup("Volkov"));

        System.out.println("Удален Sokolov: " + tab.hashtabDelete("Sokolov"));
        System.out.println("Поиск Sokolov после удаления: " + tab.hashtabLookup("Sokolov"));
    }
}