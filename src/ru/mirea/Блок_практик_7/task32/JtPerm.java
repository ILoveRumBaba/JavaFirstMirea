package ru.mirea.Блок_практик_7.task32;

import java.util.Arrays;
import java.util.Scanner;

public class JtPerm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int n = sc.nextInt();
        sc.close();
        if (n <= 0) {
            System.out.println("N должно быть больше нуля");
            return;
        }

        int[] p = new int[n];
        int[] dir = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = i + 1;
            dir[i] = -1;
        }

        int num = 1;
        print(num++, p);

        while (true) {
            int mobIdx = -1;
            for (int i = 0; i < n; i++) {
                int adj = i + dir[i];
                if (adj >= 0 && adj < n && p[i] > p[adj]) {
                    if (mobIdx == -1 || p[i] > p[mobIdx]) {
                        mobIdx = i;
                    }
                }
            }
            if (mobIdx == -1) {
                break;
            }

            int val = p[mobIdx];
            int target = mobIdx + dir[mobIdx];
            swap(p, mobIdx, target);
            swap(dir, mobIdx, target);

            for (int i = 0; i < n; i++) {
                if (p[i] > val) {
                    dir[i] = -dir[i];
                }
            }
            print(num++, p);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    private static void print(int num, int[] p) {
        StringBuilder sb = new StringBuilder();
        sb.append(num).append(": ");
        for (int i = 0; i < p.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(p[i]);
        }
        System.out.println(sb);
    }
}
