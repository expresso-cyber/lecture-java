package collections.collection_questions.LinkedList_Questions.questionSet4;

import java.util.LinkedList;
import java.util.List;

public class Q19_RemoveAndReturnFirst {
	public static void main(String[] args) {
		// 19. Write a Java program to remove and return the first element of a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		String removed = colors.removeFirst();
		System.out.println("Removed: " + removed);
		System.out.println("Remaining: " + colors);
	}
}
