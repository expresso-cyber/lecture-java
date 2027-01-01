package collections.collection_questions.ArrayListCollectionQuestions.ExtraQuestionsSolution;

import collections.Console;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class MaximumNumberInArray {
	public static void main(String[] args) {
		List<Integer> list = List.of(12,45,76,99,11,17);
		ArrayList<Integer> arr = new ArrayList<>();
		arr.addAll(list);

		if(arr.isEmpty()){
			Console.err("Array is Empty");
			return;
		}

		int max = arr.get(0);

//		Iterator<Integer> itr = arr.iterator();
//		while(itr.hasNext()){
//			int current = itr.next();
//			if(current > max){
//				max = current;
//			}
//		}

		for(int i = 0; i<arr.size();i++){
			if(max<arr.get(i)){
				max = arr.get(i);
			}
		}

		System.out.println(max);
	}
}
