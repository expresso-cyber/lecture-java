package collections.collection_questions.Priority_Queue_Questions.questionSet1;

import java.util.PriorityQueue;
import java.util.List;

public class Q04_InsertElement {
	public static void main(String[] args) {
		// 4. Write a Java program to insert a given element into a priority queue.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		numbers.offer(2);
		System.out.println(numbers);
	}
}
