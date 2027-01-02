package collections.collection_questions.ArrayListCollectionQuestions.questionSet4;

import java.util.ArrayList;
import java.util.List;

public class Q17_EmptyArrayList {
	public static void main(String[] args) {
		// 17. Write a Java program to empty an array list.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green"));
		colors.clear();
		System.out.println("After clearing: " + colors);
	}
}
