package collections.collection_questions.ArrayListCollectionQuestions.questionSet5;

import java.util.ArrayList;
import java.util.List;

public class Q22_PrintArrayListByPosition {
	public static void main(String[] args) {
		// 22. Write a Java program to print all the elements of an ArrayList using the elements' position.
		ArrayList<String> colors = new ArrayList<>(List.of("Red", "Blue", "Green"));
		for (int position = 0; position < colors.size(); position++) {
			System.out.println("Position " + position + ": " + colors.get(position));
		}
	}
}
