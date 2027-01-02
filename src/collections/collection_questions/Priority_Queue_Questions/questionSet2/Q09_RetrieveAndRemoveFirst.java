package collections.collection_questions.Priority_Queue_Questions.questionSet2;

import java.util.PriorityQueue;
import java.util.List;

public class Q09_RetrieveAndRemoveFirst {
	public static void main(String[] args) {
		// 9. Write a Java program to retrieve and remove the first element.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		System.out.println("Removed first element: " + numbers.poll());
		System.out.println("Remaining queue: " + numbers);
	}
}
