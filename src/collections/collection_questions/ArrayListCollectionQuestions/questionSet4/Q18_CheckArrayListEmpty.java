package collections.collection_questions.ArrayListCollectionQuestions.questionSet4;

import java.util.ArrayList;
import java.util.List;

public class Q18_CheckArrayListEmpty {
	public static void main(String[] args) {
		// 18. Write a Java program to test whether an array list is empty or not.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue"));
		System.out.println("Is the list empty? " + colors.isEmpty());
		colors.clear();
		System.out.println("Is the list empty after clearing? " + colors.isEmpty());
	}
}
