package collections.collection_questions.LinkedList_Questions.questionSet1;

import java.util.LinkedList;
import java.util.List;

public class Q02_IterateLinkedList {
	public static void main(String[] args) {
		// 2. Write a Java program to iterate through all elements in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		for (String color : colors) {
			System.out.println(color);
		}
	}
}
