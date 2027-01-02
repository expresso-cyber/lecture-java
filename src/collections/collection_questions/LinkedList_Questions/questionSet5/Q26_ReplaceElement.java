package collections.collection_questions.LinkedList_Questions.questionSet5;

import java.util.LinkedList;
import java.util.List;

public class Q26_ReplaceElement {
	public static void main(String[] args) {
		// 26. Write a Java program to replace an element in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		colors.set(1, "Yellow");
		System.out.println(colors);
	}
}
