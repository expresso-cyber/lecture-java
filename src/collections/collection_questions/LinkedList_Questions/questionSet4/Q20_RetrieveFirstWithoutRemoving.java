package collections.collection_questions.LinkedList_Questions.questionSet4;

import java.util.LinkedList;
import java.util.List;

public class Q20_RetrieveFirstWithoutRemoving {
	public static void main(String[] args) {
		// 20. Write a Java program to retrieve, but not remove, the first element of a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		System.out.println("First element: " + colors.getFirst());
		System.out.println("List: " + colors);
	}
}
