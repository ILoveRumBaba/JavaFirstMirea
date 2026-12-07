package ru.mirea.Блок_практик_5.task23;

public class QueueTest {
    public static void main(String[] args) {
        testModule();
        testAdt();
        testQueue(new ArrayQueue(), "ArrayQueue");
        testQueue(new LinkedQueue(), "LinkedQueue");
        System.out.println("Все тесты пройдены успешно");
    }

    private static void testModule() {
        ArrayQueueModule.clear();
        for (int i = 1; i <= 10; i++) {
            ArrayQueueModule.enqueue("M" + i);
        }
        check(ArrayQueueModule.size() == 10, "Module: размер 10");
        check("M1".equals(ArrayQueueModule.element()), "Module: первый M1");
        check("M1".equals(ArrayQueueModule.dequeue()), "Module: удаление M1");
        check("M2".equals(ArrayQueueModule.dequeue()), "Module: удаление M2");
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty(), "Module: очистка");
    }

    private static void testAdt() {
        ArrayQueueADT q = new ArrayQueueADT();
        for (int i = 1; i <= 10; i++) {
            ArrayQueueADT.enqueue(q, "A" + i);
        }
        check(ArrayQueueADT.size(q) == 10, "ADT: размер 10");
        check("A1".equals(ArrayQueueADT.element(q)), "ADT: первый A1");
        check("A1".equals(ArrayQueueADT.dequeue(q)), "ADT: удаление A1");
        check("A2".equals(ArrayQueueADT.dequeue(q)), "ADT: удаление A2");
        ArrayQueueADT.clear(q);
        check(ArrayQueueADT.isEmpty(q), "ADT: очистка");
    }

    private static void testQueue(Queue q, String name) {
        for (int i = 1; i <= 10; i++) {
            q.enqueue(i);
        }
        check(q.size() == 10, name + ": размер 10");
        check(Integer.valueOf(1).equals(q.element()), name + ": первый 1");
        check(Integer.valueOf(1).equals(q.dequeue()), name + ": удаление 1");
        check(Integer.valueOf(2).equals(q.dequeue()), name + ": удаление 2");
        q.clear();
        check(q.isEmpty(), name + ": очистка");

        boolean caught = false;
        try {
            q.dequeue();
        } catch (IllegalStateException e) {
            caught = true;
        }
        check(caught, name + ": защита от пустой очереди");
    }

    private static void check(boolean ok, String msg) {
        if (!ok) {
            throw new AssertionError("Ошибка теста: " + msg);
        }
        System.out.println("[OK] " + msg);
    }
}
