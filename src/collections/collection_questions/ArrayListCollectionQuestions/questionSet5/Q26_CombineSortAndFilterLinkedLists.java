package collections.collection_questions.ArrayListCollectionQuestions.questionSet5;

import java.util.LinkedList;

public class Q26_CombineSortAndFilterLinkedLists {
	public static void main(String[] args) {
		// 26. Create two LinkedLists of strings. Add apple, banana, orange, kiwi, grape to
		// the first, and mango, papaya, strawberry, pineapple, watermelon to the second.
		// Print both, combine them into a new LinkedList and print it, sort alphabetically
		// and print it, remove fruits starting with "p", then print the updated list.
		LinkedList<String> first = new LinkedList<>();
		first.add("apple");
		first.add("banana");
		first.add("orange");
		first.add("kiwi");
		first.add("grape");

		LinkedList<String> second = new LinkedList<>();
		second.add("mango");
		second.add("papaya");
		second.add("strawberry");
		second.add("pineapple");
		second.add("watermelon");

		System.out.println("First list: " + first);
		System.out.println("Second list: " + second);
		LinkedList<String> combined = new LinkedList<>(first);
		combined.addAll(second);
		System.out.println("Combined list: " + combined);
		combined.sort(String::compareTo);
		System.out.println("Sorted list: " + combined);
		combined.removeIf(fruit -> fruit.startsWith("p"));
		System.out.println("After removing fruits starting with p: " + combined);
	}
}
