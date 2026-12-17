package ru.mirea.Блок_практик_7.task29;

import java.util.Scanner;

public class Roads {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        int roads = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = sc.nextInt();
                if (j > i && val == 1) {
                    roads++;
                }
            }
        }
        System.out.println(roads);
        sc.close();
    }
}