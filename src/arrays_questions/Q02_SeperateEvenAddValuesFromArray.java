package arrays_questions;

public class Q02_SeperateEvenAddValuesFromArray {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5,6,7,8};
        int len = a.length;

        int[] even = new int[len];
        int[] odd = new int[len];

        int even_i = 0;
        int odd_i = 0;

        for(int i=0; i<=len-1; i++){
            if(a[i]%2==0){
                even[even_i++] = a[i];
            } else{
                odd[odd_i++] = a[i];
            }
        }

        System.out.println("Array even b[]");
        for(int i=0; i<=len-1; i++) {
            System.out.println(even[i]);
        }

        System.out.println("Array odd c[]");
        for(int i=0; i<=len-1; i++) {
            System.out.println(odd[i]);
        }
    }
}
