package collections.collection_questions.Priority_Queue_Questions.questionSet1;

import java.util.PriorityQueue;
import java.util.List;

public class Q05_RemoveAllElements {
	public static void main(String[] args) {
		// 5. Write a Java program to remove all elements from a priority queue.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		numbers.clear();
		System.out.println(numbers);
	}
}
