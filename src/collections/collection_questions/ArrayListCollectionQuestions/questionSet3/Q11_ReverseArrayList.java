package collections.collection_questions.ArrayListCollectionQuestions.questionSet3;

import java.util.ArrayList;
import java.util.Collections;

public class Q11_ReverseArrayList {
	public static void main(String[] args) {
		// 11. Write a Java program to reverse elements in an array list.

		ArrayList<String> colors = new ArrayList<>();
		colors.add("Red");
		colors.add("Blue");
		colors.add("Green");
		colors.add("Beige");

		Collections.reverse(colors);

		System.out.println("Reversed ArrayList: " + colors);
	}
}
