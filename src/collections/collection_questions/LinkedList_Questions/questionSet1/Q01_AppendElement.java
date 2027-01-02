package collections.collection_questions.LinkedList_Questions.questionSet1;

import java.util.LinkedList;
import java.util.List;

public class Q01_AppendElement {
	public static void main(String[] args) {
		// 1. Write a Java program to append the specified element to the end of a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue"));
		colors.add("Green");
		System.out.println(colors);
	}
}
