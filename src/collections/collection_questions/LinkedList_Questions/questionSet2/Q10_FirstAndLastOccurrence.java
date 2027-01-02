package collections.collection_questions.LinkedList_Questions.questionSet2;

import java.util.LinkedList;
import java.util.List;

public class Q10_FirstAndLastOccurrence {
	public static void main(String[] args) {
		// 10. Write a Java program to get the first and last occurrence of the specified elements in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green", "Blue", "Beige"));
		String target = "Blue";
		System.out.println("First occurrence: " + colors.indexOf(target));
		System.out.println("Last occurrence: " + colors.lastIndexOf(target));
	}
}
