package collections.collection_questions.ArrayListCollectionQuestions.questionSet5;

import java.util.ArrayList;
import java.util.List;

public class Q21_ReplaceSecondElement {
	public static void main(String[] args) {
		// 21. Write a Java program to replace the second element of an ArrayList with the specified element.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green"));
		colors.set(1, "Yellow");
		System.out.println("Updated list: " + colors);
	}
}
