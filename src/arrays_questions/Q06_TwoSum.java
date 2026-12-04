package arrays_questions;

import array_class_practice.Array;

import java.util.Arrays;

public class Q06_TwoSum {
	public static void main(String[] args) {
//		Method 1
//		int[] a={1,5,3,6,4};
//		int target =4;
//		boolean flag=false;
//		for(int i: a) {
//			for(int j: a) {
//				if(i+j==target) {
//					System.out.println( i + " and " + j);
//					flag=true;
//					break;
//				}
//			}
//
//			if(flag){
//				break;
//			}
//		}

		// Method 2

		int[] b = {1,3,5,6,4};
		int target = 8;

		Arrays.sort(b);

		int f = 0;
		int l =  b.length - 1;

		boolean isFound = false;

		while(f<l){
			int sum = b[f] + b[l];
			if(sum == target ){
				System.out.println("Target found => " + b[f] + " + " + b[l] + " = " + target);
				isFound = true;
				break;
			} else if(sum<target){
				f++;
			} else{
				l--;
			}
		}

		if(!isFound){
			System.out.println("No pair found for the given target");
		}
	}
}
