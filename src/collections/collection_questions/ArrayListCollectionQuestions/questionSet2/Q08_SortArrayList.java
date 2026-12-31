package collections.collection_questions.ArrayListCollectionQuestions.questionSet2;

import collections.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Q08_SortArrayList {
	public static void main(String[] args) {
		// 8. Write a Java program to sort a given array list.

		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,6,21,4,2,9,77,13));


		// Before Sorting
		Console.log(arr);

		// After Sorting
		Collections.sort(arr);
		Console.log(arr);

	}
}
