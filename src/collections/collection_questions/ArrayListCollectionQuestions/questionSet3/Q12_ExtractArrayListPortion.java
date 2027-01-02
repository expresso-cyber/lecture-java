package collections.collection_questions.ArrayListCollectionQuestions.questionSet3;

import java.util.ArrayList;
import java.util.List;

public class Q12_ExtractArrayListPortion {
	public static void main(String[] args) {
		// 12. Write a Java program to extract a portion of an array list.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green", "Beige", "White"));
		ArrayList<String> portion = new ArrayList<>(colors.subList(1, 4));
		System.out.println("Portion: " + portion);
	}
}
