package collections.collection_questions.Priority_Queue_Questions.questionSet1;

import java.util.PriorityQueue;
import java.util.List;

public class Q03_AddQueueToAnother {
	public static void main(String[] args) {
		// 3. Write a Java program to add all the elements of a priority queue to another priority queue.
		PriorityQueue<Integer> first = new PriorityQueue<>(List.of(4, 1, 3));
		PriorityQueue<Integer> second = new PriorityQueue<>(List.of(8, 6));
		first.addAll(second);
		System.out.println("Combined priority queue: " + first);
	}
}
