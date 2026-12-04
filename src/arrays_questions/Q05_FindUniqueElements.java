package arrays_questions;

public class Q05_FindUniqueElements {
	public static void main(String[] args) {
		int[] arr = {1, 2, 1, 2, 5, 6, 5, 7, 7, 45};
		boolean[] isVisited = new boolean[arr.length];

		for(int i=0; i<arr.length; i++){
			int count = 0;
			if(isVisited[i]){
				System.out.println("Duplicate found => " + "----- " + arr[i] + " skipped");
				continue;
			}
			for(int j =0; j<arr.length; j++){
				if(arr[i]==arr[j]){
					isVisited[j] = true;
					count++;
				}
			}

			if(count==1){
				System.out.println(arr[i] + " is unique element.");
			}
		}

//		for(int i=0; i<arr.length; i++){
//			System.out.println(arr[i]);
//		}
	}
}
