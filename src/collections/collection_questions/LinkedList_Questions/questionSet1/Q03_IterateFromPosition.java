package collections.collection_questions.LinkedList_Questions.questionSet1;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Q03_IterateFromPosition {
	public static void main(String[] args) {
		// 3. Write a Java program to iterate through all elements in a linked list starting at the specified position.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green", "Beige"));
		int startPosition = 2;
		ListIterator<String> iterator = colors.listIterator(startPosition);
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}
}
