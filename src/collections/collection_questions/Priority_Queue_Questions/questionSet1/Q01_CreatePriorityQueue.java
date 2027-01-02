package collections.collection_questions.Priority_Queue_Questions.questionSet1;

import java.util.PriorityQueue;
import java.util.List;

public class Q01_CreatePriorityQueue {
	public static void main(String[] args) {
		// 1. Write a Java program to create a priority queue, add some colors (strings) and print its elements.
		PriorityQueue<String> colors = new PriorityQueue<>(List.of("Red", "Blue", "Green"));
		System.out.println("Priority queue: " + colors);
	}
}
