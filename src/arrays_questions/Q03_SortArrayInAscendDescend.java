package arrays_questions;

public class Q03_SortArrayInAscendDescend {
    public static void main(String[] args) {
        // Ascending Descending

        // Method 1
        int[] a = {1, 9, 3, 4, 5, 6, 7, 8};

        // 1. Sort Ascending (Simple Nested Loop)
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        System.out.print("Ascending: ");
        for (int num : a) {
            System.out.print(num + " ");
        }

        // 2. Descending (Two-Pointer Reverse Pattern)
        int start = 0;
        int end = a.length - 1;
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }

        System.out.print("\nDescending: ");
        for (int num : a) {
            System.out.print(num + " ");
        }



        // Method 2
//        int[] a = {1,9,3,4,5,6,7,8};
//        int len = a.length;
//
//        for(int i=0; i<len-1; i++){
//            for(int j=i+1; j<len; j++){
//                if(a[i]>a[j]){
//                    int temp = a[i];
//                    a[i] = a[j];
//                    a[j] = temp;
//                }
//            }
//        }
//
//        for(int i=0; i<len; i++){
//            System.out.println(a[i]);
//        }


        // Method 3
//                int[] a = {1, 9, 3, 4, 5, 6, 7, 8};
//                int len = a.length;
//
                 // 1. Sort 'a' in Ascending order
//                for (int i = 0; i < len - 1; i++) {
//                    for (int j = i + 1; j < len; j++) {
//                        if (a[i] > a[j]) {
//                            int temp = a[i];
//                            a[i] = a[j];
//                            a[j] = temp;
//                        }
//                    }
//                }
//
//                // 2. Create 'desc' array and copy 'a' in reverse
//                int[] desc = new int[len];
//                for (int i = 0; i < len; i++) {
//                    desc[i] = a[len - 1 - i];
//                }
//
//                // 3. Print both arrays
//                System.out.print("Ascending:  ");
//                for (int i = 0; i < len; i++) {
//                    System.out.print(a[i] + " ");
//                }
//
//                System.out.print("\nDescending: ");
//                for (int i = 0; i < len; i++) {
//                    System.out.print(desc[i] + " ");
//                }
//        }

    }
}
