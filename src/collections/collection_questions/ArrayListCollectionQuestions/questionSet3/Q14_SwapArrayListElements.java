package collections.collection_questions.ArrayListCollectionQuestions.questionSet3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q14_SwapArrayListElements {
	public static void main(String[] args) {
		// 14. Write a Java program that swaps two elements in an array list.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green"));
		Collections.swap(colors, 0, 2);
		System.out.println("After swapping: " + colors);
	}
}
