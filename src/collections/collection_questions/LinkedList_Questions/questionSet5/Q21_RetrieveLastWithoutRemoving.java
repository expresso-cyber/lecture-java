package collections.collection_questions.LinkedList_Questions.questionSet5;

import java.util.LinkedList;
import java.util.List;

public class Q21_RetrieveLastWithoutRemoving {
	public static void main(String[] args) {
		// 21. Write a Java program to retrieve, but not remove, the last element of a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		System.out.println("Last element: " + colors.getLast());
		System.out.println("List: " + colors);
	}
}
