package arrays_questions;

import java.util.Scanner;

public class Q01_CreateArrayUsingUserInput {
    public static void main(String[] args) {

//        int a[] = {1,2,3,4,5};
//        int len = a.length-1;
//        for(int i=0; i<=len; i++){
//            System.out.println("Index[" + i + "] = " + a[i] );
//        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of the array: ");
        int num = sc.nextInt();

        int[] n = new int[num];

        for(int i=0; i<num; i++) {
            System.out.print("Enter element of index[" + i + "]: ");
            n[i] = sc.nextInt();
        }

        for(int i=0; i<n.length; i++){
            System.out.println(n[i]);
        }

    }
}
