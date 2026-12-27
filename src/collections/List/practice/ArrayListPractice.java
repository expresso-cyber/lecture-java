package collections.List.practice;
import array_class_practice.Array;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListPractice {
	static void main(String[] args) {
		// Q1 find Sum,Average and Min/Max
		System.out.println("******************** Q1 *************************");
		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(12,45,7,23,89,14));
		System.out.print(findSumAverageAndMinMax(arr));

		System.out.println("******************** Q2 *************************");
		//Create an ArrayList<String> containing ["Java", "SQL", "HTML", "CSS"]. Reverse the same ArrayList in place (without creating a second list and without calling Collections.reverse()) by swapping elements from both ends using get() and set() inside a while loop, then print the reversed list (["CSS", "HTML", "SQL", "Java"]). Handle null, empty, or single-element lists safely at the start.
		ArrayList<String> reversedList = new ArrayList<>(Arrays.asList("Java","SQL","HTML","CSS"));
		System.out.println(reverseArrayList(reversedList));
	}

	static ArrayList<String> reverseArrayList(ArrayList<String> list){
		if(list == null || list.isEmpty()) return list;
		int l = 0;
		int r = list.size() - 1;

		while(l<r){
			String temp = list.get(l);
			list.set(l, list.get(r));
			list.set(r,temp);
			l++;
			r--;
		}

		return list;
	}

	
	static String findSumAverageAndMinMax(ArrayList<Integer> arr){
		// Sum, Average, and Min/Max
		// Create an ArrayList<Integer> with [12, 45, 7, 23, 89, 14].
		// Using a normal for loop (get(i) and size()),
		// find the sum, average (as a double), smallest number, and largest number.
		// Handle the empty-list case first.

		if(arr == null || arr.isEmpty()) return "Array is empty";
		int sum = 0;
		double avg = 0;
		int smallest = arr.get(0);
		int largest = arr.get(0);

		for(int i =0; i<arr.size(); i++){
			sum += arr.get(i);
			avg = (double) sum/arr.size();

			if(arr.get(i)<smallest){
				smallest = arr.get(i);
			} else if(arr.get(i)>largest){
				largest = arr.get(i);
			}
		}

		return "Total: " + sum + "\nAverage: " + avg + "\nSmallest number: " + smallest + "\nLargest number: " + largest;
	};
}
