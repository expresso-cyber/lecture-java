package collections.collection_questions.ArrayListCollectionQuestions.questionSet4;

import java.util.ArrayList;
import java.util.List;

public class Q16_CloneArrayList {
	public static void main(String[] args) {
		// 16. Write a Java program to clone an array list to another array list.

		ArrayList<String> original = new ArrayList<>(List.of("Red", "Blue", "Green"));
		ArrayList<String> copy = new ArrayList<>(original);
		System.out.println("Original: " + original);
		System.out.println("Copy: " + copy);
	}
}
