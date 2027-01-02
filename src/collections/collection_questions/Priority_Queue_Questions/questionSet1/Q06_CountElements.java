package collections.collection_questions.Priority_Queue_Questions.questionSet1;

import java.util.PriorityQueue;
import java.util.List;

public class Q06_CountElements {
	public static void main(String[] args) {
		// 6. Write a Java program to count the number of elements in a priority queue.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		System.out.println("Number of elements: " + numbers.size());
	}
}
