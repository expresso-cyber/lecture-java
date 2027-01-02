package collections.collection_questions.LinkedList_Questions.questionSet3;

import java.util.LinkedList;
import java.util.List;

public class Q11_DisplayElementsAndPositions {
	public static void main(String[] args) {
		// 11. Write a Java program to display elements and their positions in a linked list.
		LinkedList<String> colors = new LinkedList<>(List.of("Red", "Blue", "Green"));
		for (int position = 0; position < colors.size(); position++) {
			System.out.println("Position " + position + ": " + colors.get(position));
		}
	}
}
