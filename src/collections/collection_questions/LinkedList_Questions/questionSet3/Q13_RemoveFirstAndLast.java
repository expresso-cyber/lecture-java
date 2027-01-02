package collections.collection_questions.LinkedList_Questions.questionSet3;

import java.util.LinkedList;
import java.util.List;

public class Q13_RemoveFirstAndLast {
	public static void main(String[] args) {
		// 13. Write a Java program to remove the first and last elements from a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		colors.removeFirst();
		colors.removeLast();
		System.out.println(colors);
	}
}
