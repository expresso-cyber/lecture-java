package collections.queue;//package collections.queue;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
public class PriorityQueueDemo {
    static void main(String[] args) {
        // min
        PriorityQueue<Integer> p = new PriorityQueue<>();
        p.add(10);
        p.add(9);
        p.add(8);
        p.add(7);
        p.add(6);
        p.add(5);
        p.add(4);
        p.add(3);
        p.add(2);
        p.add(1);

        System.out.println(p);

        while (!p.isEmpty()) {
            System.out.print(p.poll() + " ");
        }


        // max heap
        PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
        max.add(12);
        max.add(4);
        max.add(4);
        max.add(19);
        max.add(6);
        max.add(5);
        max.add(4);
        max.add(3);
        max.add(2);
        max.add(1);

//        System.out.println(p);
    }
}
