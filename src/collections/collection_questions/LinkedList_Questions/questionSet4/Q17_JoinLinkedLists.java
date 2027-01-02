package collections.collection_questions.LinkedList_Questions.questionSet4;

import java.util.LinkedList;
import java.util.List;

public class Q17_JoinLinkedLists {
	public static void main(String[] args) {
		// 17. Write a Java program to join two linked lists.
		LinkedList<String> first = new LinkedList<>(List.of("Red", "Blue"));
		LinkedList<String> second = new LinkedList<>(List.of("Green", "Beige"));
		first.addAll(second);
		System.out.println(first);
	}
}
