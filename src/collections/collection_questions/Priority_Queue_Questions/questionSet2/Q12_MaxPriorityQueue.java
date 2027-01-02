package collections.collection_questions.Priority_Queue_Questions.questionSet2;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.List;

public class Q12_MaxPriorityQueue {
	public static void main(String[] args) {
		// 12. Write a Java program to change a priority queue to a maximum-priority queue.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(Collections.reverseOrder());
		numbers.addAll(List.of(4, 1, 3, 8, 2));
		System.out.println("Maximum-priority queue: " + numbers);
		System.out.println("Element with highest priority: " + numbers.peek());
	}
}
