package collections.collection_questions.LinkedList_Questions.questionSet2;

import java.util.LinkedList;
import java.util.List;

public class Q09_InsertSeveralAtPosition {
	public static void main(String[] args) {
		// 9. Write a Java program to insert some elements at the specified position into a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Green"));
		colors.addAll(1, List.of("Blue", "Beige"));
		System.out.println(colors);
	}
}
