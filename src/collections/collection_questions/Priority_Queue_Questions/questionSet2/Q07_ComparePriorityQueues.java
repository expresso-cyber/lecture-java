package collections.collection_questions.Priority_Queue_Questions.questionSet2;

import java.util.PriorityQueue;
import java.util.List;

public class Q07_ComparePriorityQueues {
	public static void main(String[] args) {
		// 7. Write a Java program to compare two priority queues.
		PriorityQueue<Integer> first = new PriorityQueue<>(List.of(4, 1, 3));
		PriorityQueue<Integer> second = new PriorityQueue<>(List.of(3, 4, 1));
		System.out.println("Queues contain the same elements: " + first.containsAll(second) + " and " + second.containsAll(first));
	}
}
