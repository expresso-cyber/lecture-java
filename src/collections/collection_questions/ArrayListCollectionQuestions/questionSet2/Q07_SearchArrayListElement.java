package collections.collection_questions.ArrayListCollectionQuestions.questionSet2;
import collections.Console;

import java.util.ArrayList;
import java.util.List;

public class Q07_SearchArrayListElement {
	public static void main(String[] args) {
		// 7. Write a Java program to search for an element in an array list.

		searchElementInArrayList(List.of(1,2,4,5,3,2),3);
		searchElementInArrayList(List.of(5,2,45,12,99,32),8);
		searchElementInArrayList(List.of(1,2,4,5,38,21),21);
	}

	static <T> void searchElementInArrayList(List<T> list, T value){
		ArrayList<T> arr = new ArrayList<>(list);
		int index = arr.indexOf(value);

		if(index>=0 && index<arr.size()){
			Console.log("Found the element %s at index %d%n", value, index );
		} else{
			Console.err("Element %s is not present at any index! %n", value);
		}
	}
}
