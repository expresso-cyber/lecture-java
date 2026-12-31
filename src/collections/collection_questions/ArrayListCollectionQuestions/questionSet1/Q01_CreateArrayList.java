package collections.collection_questions.ArrayListCollectionQuestions.questionSet1;

import java.util.ArrayList;

public class Q01_CreateArrayList {
	public static void main(String[] args) {
		// 1. Write a Java program to create an array list, add some colors (strings) and print out the collection.

		ArrayList<String> arr = new ArrayList<>();

		arr.add("Red");
		arr.add("Blue");
		arr.add("Green");
		arr.add("Beige");

		System.out.println("Created an ArrayList: " + arr);


	}
}
