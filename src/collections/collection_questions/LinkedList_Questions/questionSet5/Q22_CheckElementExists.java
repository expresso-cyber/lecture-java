package collections.collection_questions.LinkedList_Questions.questionSet5;

import java.util.LinkedList;
import java.util.List;

public class Q22_CheckElementExists {
	public static void main(String[] args) {
		// 22. Write a Java program to check if a particular element exists in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		System.out.println("Contains Blue? " + colors.contains("Blue"));
	}
}
