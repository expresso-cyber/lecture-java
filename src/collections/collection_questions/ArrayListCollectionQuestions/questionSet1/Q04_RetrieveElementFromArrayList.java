package collections.collection_questions.ArrayListCollectionQuestions.questionSet1;

import java.util.ArrayList;
import java.util.Arrays;

public class Q04_RetrieveElementFromArrayList {
	static void main(String[] args) {
		// 4. Write a Java program to retrieve an element (at a specified index) from a given array list.

		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(10,23,4,3,2,1));

		// we will use get method to retrieve an element from the ArrayList
		int indexElem = arr.get(2);
		System.out.println(indexElem);


	}
}
