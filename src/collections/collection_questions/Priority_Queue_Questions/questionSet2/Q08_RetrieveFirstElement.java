package collections.collection_questions.Priority_Queue_Questions.questionSet2;

import java.util.PriorityQueue;
import java.util.List;

public class Q08_RetrieveFirstElement {
	public static void main(String[] args) {
		// 8. Write a Java program to retrieve the first element of the priority queue.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		System.out.println("First (highest-priority) element: " + numbers.peek());
	}
}
