package collections.collection_questions.ArrayListCollectionQuestions.questionSet4;

import java.util.ArrayList;
import java.util.List;

public class Q20_IncreaseArrayListCapacity {
	public static void main(String[] args) {
		// 20. Write a Java program to increase an array list size.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green"));
		colors.ensureCapacity(20);
		System.out.println("ArrayList (capacity ensured for at least 20 elements): " + colors);
	}
}
