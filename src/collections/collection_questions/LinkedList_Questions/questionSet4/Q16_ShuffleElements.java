package collections.collection_questions.LinkedList_Questions.questionSet4;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Q16_ShuffleElements {
	public static void main(String[] args) {
		// 16. Write a Java program to shuffle elements in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green", "Beige"));
		Collections.shuffle(colors);
		System.out.println("Shuffled list: " + colors);
	}
}
