package collections.collection_questions.LinkedList_Questions.questionSet3;

import java.util.LinkedList;
import java.util.List;

public class Q12_RemoveSpecifiedElement {
	public static void main(String[] args) {
		// 12. Write a Java program to remove a specified element from a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		colors.remove("Blue");
		System.out.println(colors);
	}
}
