package collections.collection_questions.LinkedList_Questions.questionSet2;

import java.util.LinkedList;
import java.util.List;

public class Q06_InsertAtFirstAndLast {
	public static void main(String[] args) {
		// 6. Write a Java program to insert elements into the linked list at the first and last positions.
		LinkedList<String> colors = new LinkedList<>(List.of("Blue"));
		colors.addFirst("Red");
		colors.addLast("Green");
		System.out.println(colors);
	}
}
