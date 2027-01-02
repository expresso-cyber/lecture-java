package collections.collection_questions.ArrayListCollectionQuestions.questionSet5;

import java.util.LinkedList;
import java.util.Random;

public class Q25_LinkedListSumAndRemoveEven {
	public static void main(String[] args) {
		// 25. Create a LinkedList of integers, add 10 random numbers from 1 to 50, and print
		// it. Calculate and print the sum, remove all even numbers, and print the updated list.
		Random random = new Random();
		LinkedList<Integer> numbers = new LinkedList<>();
		for (int i = 0; i < 10; i++) {
			numbers.add(random.nextInt(50) + 1);
		}

		System.out.println("LinkedList: " + numbers);
		int sum = 0;
		for (int number : numbers) {
			sum += number;
		}
		System.out.println("Sum: " + sum);

		numbers.removeIf(number -> number % 2 == 0);
		System.out.println("After removing even numbers: " + numbers);
	}
}
