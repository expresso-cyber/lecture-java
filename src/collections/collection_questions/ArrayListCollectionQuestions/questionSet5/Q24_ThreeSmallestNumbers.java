package collections.collection_questions.ArrayListCollectionQuestions.questionSet5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Q24_ThreeSmallestNumbers {
	public static void main(String[] args) {
		// 24. Create an ArrayList of integers and add 20 random numbers from 1 to 50. Find
		// and print the three smallest numbers. Remove all occurrences of the smallest number
		// and print the updated ArrayList.
		Random random = new Random();
		ArrayList<Integer> numbers = new ArrayList<>();
		for (int i = 0; i < 20; i++) {
			numbers.add(random.nextInt(50) + 1);
		}

		ArrayList<Integer> sorted = new ArrayList<>(numbers);
		Collections.sort(sorted);
		System.out.println("Numbers: " + numbers);
		System.out.println("Three smallest numbers: " + sorted.subList(0, 3));

		int smallest = sorted.get(0);
		numbers.removeIf(number -> number.equals(smallest));
		System.out.println("After removing all occurrences of " + smallest + ": " + numbers);
	}
}
