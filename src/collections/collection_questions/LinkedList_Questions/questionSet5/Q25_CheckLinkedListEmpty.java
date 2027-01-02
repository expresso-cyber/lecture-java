package collections.collection_questions.LinkedList_Questions.questionSet5;

import java.util.LinkedList;
import java.util.List;

public class Q25_CheckLinkedListEmpty {
	public static void main(String[] args) {
		// 25. Write a Java program to check if a linked list is empty or not.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue"));
		System.out.println("Is empty? " + colors.isEmpty());
		colors.clear();
		System.out.println("Is empty after clearing? " + colors.isEmpty());
	}
}
