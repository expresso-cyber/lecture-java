package collections.collection_questions.LinkedList_Questions.questionSet3;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Q15_SwapElements {
	public static void main(String[] args) {
		// 15. Write a Java program that swaps two elements in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		Collections.swap(colors, 0, 2);
		System.out.println(colors);
	}
}
