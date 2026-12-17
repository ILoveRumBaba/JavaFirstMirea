package ru.mirea.Блок_практик_7.task31;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class ProcApp {
    private static final Path FILE = Paths.get("PROCS.TXT");

    public static void main(String[] args) {
        Tree23 tree = new Tree23();
        load(tree);
        Scanner sc = new Scanner(System.in);

        System.out.println("Команды: L, Dn, An, S, E");
        while (true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) {
                break;
            }
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            char cmd = Character.toUpperCase(line.charAt(0));
            if (cmd == 'E') {
                break;
            }
            if (cmd == 'L') {
                tree.printPost();
            } else if (cmd == 'S') {
                save(tree);
            } else if (cmd == 'D') {
                Integer key = parseKey(line.substring(1).trim());
                if (key == null) {
                    System.out.println("Укажите корректный ключ");
                } else if (!tree.delete(key)) {
                    System.out.println("Запись с ключом " + key + " не найдена");
                } else {
                    System.out.println("Запись " + key + " удалена");
                }
            } else if (cmd == 'A') {
                Integer key = parseKey(line.substring(1).trim());
                if (key == null) {
                    System.out.println("Укажите корректный ключ");
                } else if (tree.contains(key)) {
                    System.out.println("Запись с ключом " + key + " уже существует");
                } else {
                    Proc proc = readProc(sc, key);
                    if (proc != null) {
                        tree.insert(proc);
                        System.out.println("Запись " + key + " добавлена");
                    }
                }
            } else {
                System.out.println("Неизвестная команда");
            }
        }
        sc.close();
    }

    private static Integer parseKey(String s) {
        try {
            int val = Integer.parseInt(s);
            return val > 0 ? val : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Proc readProc(Scanner sc, int key) {
        try {
            System.out.print("Название: ");
            String name = sc.nextLine().trim();
            System.out.print("Тактовая частота (ГГц): ");
            double clock = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Кеш (Кб): ");
            int cache = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Частота шины (ГГц): ");
            double bus = Double.parseDouble(sc.nextLine().trim());
            System.out.print("SPECint: ");
            int specInt = Integer.parseInt(sc.nextLine().trim());
            System.out.print("SPECfp: ");
            int specFp = Integer.parseInt(sc.nextLine().trim());
            return new Proc(key, name, clock, cache, bus, specInt, specFp);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода числовых полей");
            return null;
        }
    }

    private static void load(Tree23 tree) {
        if (!Files.exists(FILE)) {
            System.out.println("Файл PROCS.TXT не найден, дерево пусто");
            return;
        }
        try {
            List<String> lines = Files.readAllLines(FILE, StandardCharsets.UTF_8);
            for (String line : lines) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String[] parts = trimmed.split(",");
                if (parts.length != 7) {
                    continue;
                }
                int key = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                double clock = Double.parseDouble(parts[2].trim());
                int cache = Integer.parseInt(parts[3].trim());
                double bus = Double.parseDouble(parts[4].trim());
                int specInt = Integer.parseInt(parts[5].trim());
                int specFp = Integer.parseInt(parts[6].trim());
                tree.insert(new Proc(key, name, clock, cache, bus, specInt, specFp));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Ошибка чтения PROCS.TXT: " + e.getMessage());
        }
    }

    private static void save(Tree23 tree) {
        try (BufferedWriter writer = Files.newBufferedWriter(FILE, StandardCharsets.UTF_8)) {
            for (Proc p : tree.getRecords()) {
                writer.write(p.toLine());
                writer.newLine();
            }
            System.out.println("Данные сохранены в PROCS.TXT");
        } catch (IOException e) {
            System.out.println("Ошибка записи PROCS.TXT: " + e.getMessage());
        }
    }
}
