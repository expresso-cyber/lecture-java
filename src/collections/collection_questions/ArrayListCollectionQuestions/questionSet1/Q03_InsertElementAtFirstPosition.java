package collections.collection_questions.ArrayListCollectionQuestions.questionSet1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q03_InsertElementAtFirstPosition {
	static void main(String[] args) {
		// 3. Write a Java program to insert an element into the array list at the first position.

		List<Integer> arr = new ArrayList<>(Arrays.asList(1,3,4,5,6,84,22,10,11));

		// Before inserting element at index 0
		System.out.println(arr);
		arr.add(0,77);

		// After inserting element at index 0
		System.out.println(arr);




	}
}
