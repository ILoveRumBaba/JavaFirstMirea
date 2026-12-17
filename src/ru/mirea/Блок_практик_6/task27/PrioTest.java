package ru.mirea.Блок_практик_6.task27;

import java.util.PriorityQueue;
import java.util.Queue;

public class PrioTest {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();
        int[] nums = {42, 15, 8, 99, 23, 4, 61, 17, 30, 11};
        for (int n : nums) {
            pq.add(n);
        }

        System.out.println("Извлеченные элементы по приоритету:");
        for (int i = 0; i < 4; i++) {
            System.out.println(pq.poll());
        }
    }
}
