package collections.collection_questions.ArrayListCollectionQuestions.questionSet3;

import java.util.ArrayList;
import java.util.List;

public class Q13_CompareArrayLists {
	public static void main(String[] args) {
		// 13. Write a Java program to compare two array lists.
		ArrayList<String> first = new ArrayList<>(List.of("Red", "Blue", "Green"));
		ArrayList<String> second = new ArrayList<>(List.of("Red", "Blue", "Green"));
		System.out.println("Lists are equal: " + first.equals(second));
	}
}
