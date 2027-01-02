package collections.collection_questions.LinkedList_Questions.questionSet1;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Q04_IterateInReverse {
	public static void main(String[] args) {
		// 4. Write a Java program to iterate a linked list in reverse order.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		Iterator<String> iterator = colors.descendingIterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}
}
