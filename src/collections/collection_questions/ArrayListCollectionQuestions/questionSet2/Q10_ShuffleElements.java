package collections.collection_questions.ArrayListCollectionQuestions.questionSet2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Q10_ShuffleElements {
	public static void main(String[] args) {
		// 10. Write a Java program to shuffle elements in an array list.

		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(12,13,45,63,23,91,12,15));
		Collections.shuffle(arr);
		System.out.println("Shuffled ArrayList: " + arr);
	}
}
