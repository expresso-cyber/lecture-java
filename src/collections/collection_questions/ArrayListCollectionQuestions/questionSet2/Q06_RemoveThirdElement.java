package collections.collection_questions.ArrayListCollectionQuestions.questionSet2;

import collections.Console;

import java.util.ArrayList;
import java.util.List;

public class Q06_RemoveThirdElement {
	public static void main(String[] args) {
		List<String> list = List.of("hello","hey","hii","how","clear");
		ArrayList<String> arr = new ArrayList<>(list);
		String output = RemoveThirdElement(arr);
		Console.log(output);
	}

	static String RemoveThirdElement(List<String> collect){
		// 6. Write a Java program to remove the third element from an array list.

		ArrayList<String> arr = new ArrayList<>(collect);
		int index = 4;

		// Before removing
		Console.log("Before: %s%n", arr);

		// we will use remove method to remove any element at a specific index
		if(index>=0 && index<arr.size()){  // adding index bounds logic
			// After Removing
			arr.remove(index);
			return "After: " + arr;
		} else{
			Console.log("Index %d is out of bounds for length %d", index, arr.size());
			return "";
		}
	}
}
