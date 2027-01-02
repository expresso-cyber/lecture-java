package collections.collection_questions.LinkedList_Questions.questionSet1;

import java.util.LinkedList;
import java.util.List;

public class Q05_InsertAtPosition {
	public static void main(String[] args) {
		// 5. Write a Java program to insert the specified element at the specified position in the linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Green"));
		colors.add(1, "Blue");
		System.out.println(colors);
	}
}
