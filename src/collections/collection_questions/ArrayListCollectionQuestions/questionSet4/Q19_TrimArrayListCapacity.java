package collections.collection_questions.ArrayListCollectionQuestions.questionSet4;

import java.util.ArrayList;
import java.util.List;

public class Q19_TrimArrayListCapacity {
	public static void main(String[] args) {
		// 19. Write a Java program for trimming the capacity of an array list.
		ArrayList<String> colors = new ArrayList<>(20);
		colors.addAll(List.of("Red", "Blue", "Green"));
		colors.trimToSize();
		System.out.println("ArrayList after trimming capacity: " + colors);
	}
}
