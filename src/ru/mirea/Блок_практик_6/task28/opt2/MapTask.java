package ru.mirea.Блок_практик_6.task28.opt2;

import java.util.HashMap;
import java.util.Map;

public class MapTask {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Алексей");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Дмитрий");
        map.put("Кузнецов", "Максим");
        map.put("Попов", "Алексей");
        map.put("Соколов", "Сергей");
        map.put("Лебедев", "Иван");
        map.put("Козлов", "Андрей");
        map.put("Новиков", "Никита");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String name : map.values()) {
            counts.put(name, counts.getOrDefault(name, 0) + 1);
        }
        int res = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                res += count;
            }
        }
        return res;
    }

    public static int getSameLastNameCount(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String lastName : map.keySet()) {
            counts.put(lastName, counts.getOrDefault(lastName, 0) + 1);
        }
        int res = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                res += count;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        HashMap<String, String> map = createMap();
        getSameFirstNameCount(map);
        getSameLastNameCount(map);
    }
}