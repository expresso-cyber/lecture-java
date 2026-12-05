package methods_questions;

public class questions {
	public static void main(String[] args) {

		// Q1 Find Smallest
		double getSmallestVal = SmallestNum(25,37,29);
		System.out.println(getSmallestVal + " is smallest number.");

		// Q2 Find Average
		double getAverage = FindAverage(36,55,22);
		System.out.printf("Average is %.2f.%n" , getAverage);

		// Q3 Find Middle characters
		String chars = FindMiddleChar("mangumans");
		System.out.println("Middle character is " + chars);

		// Q4 Count Vowels
		int vowels = CountVowels("w3resource");
		System.out.println("Number of Vowels in the string: " + vowels);

		// Q5 Count Words
		int words = CountWords("The quick brown fox jumps over the lazy dog.");
		System.out.println("Number of words in the string: " + words);

		// Q6 Sum of Digits
		int digitSum = SumOfDigits(25);
		System.out.println("The sum is " + digitSum);

		// Q9 Check All Digits Even
		boolean allEven = AllDigitsEven(8642);
		System.out.println("Every digit is even: " + allEven);

		// Q10 Check All Vowels
		boolean allVowels = AllVowels("AIEEE");
		System.out.println("All characters are vowels: " + allVowels);

	}


	static double SmallestNum(double n1, double n2, double n3){
		double min = n1;

		if (n2 < min) {
			min = n2;
		}

		if(n3 < min){
			min = n3;
		}

		return min;
	}


	static double FindAverage(double n1, double n2, double n3){
		return (n1+n2+n3)/3;
	}


	static String FindMiddleChar(String str){
		int middle = str.length()/2;
		String middlechars = "";
		if (str.length()%2==0){
			middlechars += str.charAt(middle - 1) + "" + str.charAt(middle);
		} else {
			middlechars += str.charAt(middle);
		}
		return middlechars;
	}


	static int CountVowels(String str){
		int count = 0;
		str = str.toLowerCase();

		for(int i = 0; i < str.length(); i++){
			char ch = str.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
				count++;
			}
		}

		return count;
	}


	static int CountWords(String str){
		int count = 1;

		for(int i = 0; i < str.length(); i++){
			if(str.charAt(i) == ' '){
				count++;
			}
		}

		return count;
	}


	static int SumOfDigits(int num){
		int sum = 0;

		while(num > 0){
			int digit = num % 10;
			sum += digit;
			num = num / 10;
		}

		return sum;
	}


	static boolean AllDigitsEven(int num){
		while(num > 0){
			int digit = num % 10;
			if(digit % 2 != 0){
				return false;
			}
			num = num / 10;
		}

		return true;
	}


	static boolean AllVowels(String str){
		str = str.toLowerCase();

		for(int i = 0; i < str.length(); i++){
			char ch = str.charAt(i);
			if(ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u'){
				return false;
			}
		}

		return true;
	}

}
