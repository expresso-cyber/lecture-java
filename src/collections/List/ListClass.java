package collections.List;

import java.util.*;
import java.util.stream.Collectors;

public class ListClass {
	static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(10);
		arr.add(203);
		arr.add(30);
		arr.add(40);
		arr.add(50);
		arr.add(35);

		System.out.println(arr);

		// creating two ArrayList object for adding odd numbers and even numbers
		ArrayList<Integer> odd = new ArrayList<>();
		ArrayList<Integer> even = new ArrayList<>();

		// for loop
		System.out.println("***************for loop**************");
		for (int i = 0; i < arr.size(); i++) {
			if (arr.get(i) % 2 == 0) {
				even.add(arr.get(i));
			} else {
				odd.add(arr.get(i));
			}
		}

		System.out.println("Odd: " + odd);
		System.out.println("Even" + even);

		// while loop
		System.out.println("*************** while loop **************");
		int p = 0;
		while (p < arr.size()) {
			System.out.println(arr.get(p));
			p++;
		}

		// do while
		int x = 0;
		System.out.println("*************** do loop **************");
		do {
			System.out.println(arr.get(x));
			x++;
		} while (x < arr.size());

//      for in
		System.out.println("*************** for in loop **************");
        for( int j : arr){
            System.out.println(j);
        }

		// for each
		System.out.println("*************** for each loop **************");
		arr.forEach(num -> System.out.println(num));

		// Iterator
		System.out.println("*************** iterator **************");
		Iterator<Integer> itr = arr.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		// ListIterator
		System.out.println("*************** ListIterator loop **************");
		ListIterator<Integer> list = arr.listIterator();
		while(list.hasNext()){
			System.out.println(list.next());
		}

		System.out.println('\n');

		while(list.hasPrevious()){
			System.out.println(list.previous());
		}

		// Stream API class
		System.out.println("*************** Stream API **************");

		// even Numbers
		List<Integer> evenNums = arr.stream().filter(i -> i % 2 == 0).toList();
		System.out.println(evenNums);

		// odd numbers
		List<Integer> oddNums = arr.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
		System.out.println(oddNums);

		// multiply each even number by 2
		List<Integer> doubleEvenNums = arr.stream().filter(i -> i % 2 == 0).map(i -> i * 2).collect(Collectors.toList());
		System.out.println(doubleEvenNums);

		// multiply each odd number by 3
		List<Integer> tripleOddNums = arr.stream().filter(i -> i % 2 != 0).map(i -> i * 3).collect(Collectors.toList());
		System.out.println(tripleOddNums);


		System.out.println("*************** isValidParenthesis method **************");
		System.out.println(isValidParenthesis1("{[]}"));
		System.out.println(isValidParenthesis1("{[]}()"));
		System.out.println(isValidParenthesis1("(){[]}"));
		System.out.println(isValidParenthesis1("{[]}"));



		// Stack
		System.out.println("*************** Stack Class **************");
		Stack<Integer> stack = new Stack<>();
		stack.push(10);
		stack.push(13);
		stack.push(16);
		stack.push(11);
		stack.push(199);
		System.out.println(stack);

		// Using String
		System.out.println("*************** Using String to solve validParenthesis Problem **************");
		System.out.println(isValidParenthesis("(({))"));

		// using ArrayList<>
		System.out.println(isValidParenthesis3("((("));


	}

	// using ArrayList
	static boolean isValidParenthesis3(String str) {
		if (str == null || str.length() % 2 != 0) return false;

		List<Character> list = new ArrayList<>();

		for (char ch : str.toCharArray()) {
			if (ch == '(') {
				list.add(')');
			} else if (ch == '{') {
				list.add('}');
			} else if (ch == '[') {
				list.add(']');
			} else if (list.isEmpty() || list.remove(list.size() - 1) != ch) {
				return false;
			}
		}

		return list.isEmpty();
	}

	// valid parenthesis leetcode problem using Stack
	static boolean isValidParenthesis1(String str) {
		if(str == null) return false;
		Stack<Character> stack = new Stack<>();

		for (char ch : str.toCharArray()) {
			if (ch == '{' || ch == '[' || ch == '(') stack.push(ch);
			else {
				if(stack.isEmpty()) return false;
				char top = stack.pop();
				if ( ch == '}' && top != '{' || ch == ')' && top != '(' || ch == ']' && top != '[' ) return false;
			}
		};
		return stack.isEmpty();
	};

	static boolean isValidParenthesis(String str) {
		if (str == null) return false;

		while (str.contains("()") || str.contains("{}") || str.contains("[]")) {
			str = str.replace("()", "")
					.replace("{}", "")
					.replace("[]", "");
		}

		return str.isEmpty();
	}

}
