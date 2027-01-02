package collections.collection_questions.Priority_Queue_Questions.questionSet1;

import java.util.PriorityQueue;
import java.util.List;

public class Q02_IteratePriorityQueue {
	public static void main(String[] args) {
		// 2. Write a Java program to iterate through all elements in the priority queue.
		PriorityQueue<String> colors = new PriorityQueue<>(List.of("Red", "Blue", "Green"));
		for (String color : colors) {
			System.out.println(color);
		}
	}
}
