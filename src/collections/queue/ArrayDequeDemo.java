package collections.queue;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        arrayDeque.add(10);
        arrayDeque.add(40);
        arrayDeque.add(10);
        arrayDeque.add(70);

        System.out.println(arrayDeque);

        arrayDeque.addFirst(100);
        arrayDeque.addLast(200);

        System.out.println(arrayDeque);

        arrayDeque.removeFirst();
        arrayDeque.removeLast();

        System.out.println(arrayDeque);
    }
}
