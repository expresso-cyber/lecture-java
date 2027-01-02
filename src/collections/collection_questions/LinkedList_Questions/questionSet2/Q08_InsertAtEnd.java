package collections.collection_questions.LinkedList_Questions.questionSet2;

import java.util.LinkedList;
import java.util.List;

public class Q08_InsertAtEnd {
	public static void main(String[] args) {
		// 8. Write a Java program to insert the specified element at the end of a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue"));
		colors.addLast("Green");
		System.out.println(colors);
	}
}
