package collections.collection_questions.LinkedList_Questions.questionSet2;

import java.util.LinkedList;
import java.util.List;

public class Q07_InsertAtFront {
	public static void main(String[] args) {
		// 7. Write a Java program to insert the specified element at the front of a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Blue", "Green"));
		colors.addFirst("Red");
		System.out.println(colors);
	}
}
