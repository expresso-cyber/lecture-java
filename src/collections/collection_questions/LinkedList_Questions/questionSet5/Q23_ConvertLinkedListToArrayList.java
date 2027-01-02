package collections.collection_questions.LinkedList_Questions.questionSet5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Q23_ConvertLinkedListToArrayList {
	public static void main(String[] args) {
		// 23. Write a Java program to convert a linked list to an array list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		ArrayList<String> arrayList = new ArrayList<>(colors);
		System.out.println("ArrayList: " + arrayList);
	}
}
