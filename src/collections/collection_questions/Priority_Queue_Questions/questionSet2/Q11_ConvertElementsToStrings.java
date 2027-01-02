package collections.collection_questions.Priority_Queue_Questions.questionSet2;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.List;

public class Q11_ConvertElementsToStrings {
	public static void main(String[] args) {
		// 11. Write a Java program to convert priority queue elements to string representations.
		PriorityQueue<Integer> numbers = new PriorityQueue<>(List.of(4, 1, 3));
		ArrayList<String> strings = new ArrayList<>();
		for (Integer number : numbers) {
			strings.add(String.valueOf(number));
		}
		System.out.println(strings);
	}
}
