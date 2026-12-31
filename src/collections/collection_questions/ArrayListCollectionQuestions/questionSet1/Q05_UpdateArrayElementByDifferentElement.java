package collections.collection_questions.ArrayListCollectionQuestions.questionSet1;

import java.util.ArrayList;
import java.util.List;

public class Q05_UpdateArrayElementByDifferentElement {
	static void main(String[] args) {
		// 5. Write a Java program to update an array element by the given element.

		List<Integer> arr = new ArrayList<>();
		arr.add(1);
		arr.add(4);
		arr.add(9);
		arr.add(63);
		arr.add(11);

		// before updating an element
		System.out.println("Before: " + arr);

		int index = 9;

		// if-else logic, to prevent the occurrence of IndexOutOfBoundsException
		if(index>=0 && index<arr.size()){
			// to update the element with another element we will use set method
			arr.set(index,94);
			System.out.println("After: " +  arr);
		} else{
			System.err.printf("Index %d out of bounds for length %d%n", index, arr.size() );
		}

		// error handline using try catch
//		try{
//			// after updating an element
//			arr.set(index,55);
//			System.out.println("After: " +  arr);
//		} catch(IndexOutOfBoundsException e){
//			System.out.println("ERROR => " + e.getMessage());
//		}
	}
}
