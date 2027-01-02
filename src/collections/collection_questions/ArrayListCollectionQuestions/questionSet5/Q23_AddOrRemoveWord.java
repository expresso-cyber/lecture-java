package collections.collection_questions.ArrayListCollectionQuestions.questionSet5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q23_AddOrRemoveWord {
	public static void main(String[] args) {
		// 23. Create an ArrayList of strings and add 7 unique words. Prompt the user to enter
		// a word and search the ArrayList for it. If found, remove it and print the updated
		// ArrayList. If not found, add it and print the updated ArrayList.

		ArrayList<String> words = new ArrayList<>(List.of("apple", "book", "cloud", "dance", "earth", "flower", "green"));
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a word: ");
		String word = scanner.nextLine().trim();

		String matchingWord = null;
		for (String existingWord : words) {
			if (existingWord.equalsIgnoreCase(word)) {
				matchingWord = existingWord;
				break;
			}
		}

		if (matchingWord != null) {
			words.remove(matchingWord);
			System.out.println("Word found and removed.");
		} else {
			words.add(word);
			System.out.println("Word not found and added.");
		}

		System.out.println("Updated list: " + words);
	}
}
