package collections.collection_questions.LinkedList_Questions.questionSet5;

import java.util.LinkedList;
import java.util.List;

public class Q24_CompareLinkedLists {
	public static void main(String[] args) {
		// 24. Write a Java program to compare two linked lists.
		LinkedList<String> first = new LinkedList<>(List.of("Red", "Blue", "Green"));
		LinkedList<String> second = new LinkedList<>(List.of("Red", "Blue", "Green"));
		System.out.println("Lists are equal: " + first.equals(second));
	}
}
