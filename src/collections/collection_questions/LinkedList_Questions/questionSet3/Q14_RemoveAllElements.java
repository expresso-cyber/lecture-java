package collections.collection_questions.LinkedList_Questions.questionSet3;

import java.util.LinkedList;
import java.util.List;

public class Q14_RemoveAllElements {
	public static void main(String[] args) {
		// 14. Write a Java program to remove all elements from a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		colors.clear();
		System.out.println(colors);
	}
}
