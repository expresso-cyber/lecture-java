package collections.collection_questions.LinkedList_Questions.questionSet4;

import java.util.LinkedList;
import java.util.List;

public class Q18_CopyLinkedList {
	public static void main(String[] args) {
		// 18. Write a Java program to copy a linked list to another linked list.
		LinkedList<String> original = new LinkedList<>(List.of("Red", "Blue", "Green"));
		LinkedList<String> copy = new LinkedList<>(original);
		System.out.println("Original: " + original);
		System.out.println("Copy: " + copy);
	}
}
