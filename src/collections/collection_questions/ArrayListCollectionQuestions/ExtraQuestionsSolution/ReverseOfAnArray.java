package collections.collection_questions.ArrayListCollectionQuestions.ExtraQuestionsSolution;

import java.util.ArrayList;
import java.util.Arrays;

public class ReverseOfAnArray {
	static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(12,11,45,5,9,91,18));

		int l = 0;
		int r = arr.size() - 1;

		System.out.println("Array Before Reversed: " + arr);
		while(l<r){
			Integer temp = arr.get(l);
			arr.set(l,arr.get(r));
			arr.set(r,temp);

			l++;
			r--;
		}

		System.out.println("Reversed Array: " + arr);


	}
}
