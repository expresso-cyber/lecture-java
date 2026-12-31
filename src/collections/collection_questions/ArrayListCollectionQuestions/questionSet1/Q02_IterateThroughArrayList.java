package collections.collection_questions.ArrayListCollectionQuestions.questionSet1;

import java.util.ArrayList;

public class Q02_IterateThroughArrayList {
	public static void main(String[] args) {
		// 2. Write a Java program to iterate through all elements in an array list.

		ArrayList<Integer> arr = new ArrayList<>();

		arr.add(2);
		arr.add(5);
		arr.add(7);
		arr.add(45);
		arr.add(21);
		arr.add(24);

		// method 1
//		for(int elem: arr){
//			System.out.println(elem);
//		}

		// method 2
		arr.forEach( (e) -> System.out.println(e));

	}
}
