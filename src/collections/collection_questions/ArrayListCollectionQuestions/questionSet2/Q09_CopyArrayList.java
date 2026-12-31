package collections.collection_questions.ArrayListCollectionQuestions.questionSet2;

import collections.Console;

import java.util.ArrayList;
import java.util.Arrays;

public class Q09_CopyArrayList {
	public static void main(String[] args) {
		// 9. Write a Java program to copy one array list into another.

		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(12,13,45,63,23,91,12,15));

		ArrayList<Integer> newArr = new ArrayList<>();
		newArr.addAll(arr);


		Console.log("*************** Before ***********************");
		System.out.printf("Original Array: %s%n" , arr);
		System.out.printf("Copy Array: %s%n%n", newArr);

		newArr.add(20);

		Console.log("*************** After ***********************");
		System.out.printf("Original Array: %s%n" , arr);
		System.out.printf("Copy Array: %s%n", newArr);
	}
}
