package ru.mirea.Блок_практик_5.task22;

import java.util.Scanner;

public class RpnConsole {
    public static void main(String[] args) {
        RpnModel model = new RpnModel();
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите выражение в RPN через пробел (например: 2 3 * 4 5 * +) или exit:");

        while (true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) {
                break;
            }
            String line = sc.nextLine().trim();
            if ("exit".equalsIgnoreCase(line)) {
                break;
            }
            try {
                double res = model.eval(line);
                System.out.println("Результат: " + res);
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        sc.close();
    }
}
