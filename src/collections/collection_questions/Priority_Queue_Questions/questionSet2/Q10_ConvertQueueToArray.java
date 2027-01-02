package collections.collection_questions.Priority_Queue_Questions.questionSet2;

import java.util.PriorityQueue;
import java.util.List;
import java.util.Arrays;

public class Q10_ConvertQueueToArray {
	public static void main(String[] args) {
		// 10. Write a Java program to convert a priority queue to an array containing all its elements.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		Object[] elements = numbers.toArray();
		System.out.println(Arrays.toString(elements));
	}
}
