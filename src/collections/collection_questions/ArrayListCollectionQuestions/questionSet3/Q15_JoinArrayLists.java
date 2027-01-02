package collections.collection_questions.ArrayListCollectionQuestions.questionSet3;

import java.util.ArrayList;
import java.util.List;

public class Q15_JoinArrayLists {
	public static void main(String[] args) {
		// 15. Write a Java program to join two array lists.
		ArrayList<String> first = new ArrayList<>(List.of("Red", "Blue"));
		ArrayList<String> second = new ArrayList<>(List.of("Green", "Beige"));
		first.addAll(second);
		System.out.println("Joined list: " + first);
	}
}
