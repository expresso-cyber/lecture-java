package xtra_loops_questions.package1;

public class Q03_PrintEvenNumbers {
    public static void main(String[] args) {
        // Practice Problem: Write a program that prints all even numbers between 1 and 50.
        //Exercise purpose: To combine a for loop with a conditional check, and to practice using the modulus operator to test divisibility.
        //Given Input: (None)
        //Expected Output: 2 4 6 8 … 48 50

        // Here 4 methods are listed by which we can find whether
        // the number is Even/Odd

        // 1). Using modulo operator
        for(int i=1; i<=50; i++){
            if((i%2)==0){
                System.out.print(i + " ");
            }
        }

        // 2) Using Mathematics calculation
//        for(int i=1; i<=50; i++){
//            if(i-(i/2)*2==0){
//                System.out.print(i + " ");
//            }
//        }

        // 3) Using Bitwise & operator, it checks if the last bit of number is 1 or 0
        // if it is 1 then it is odd number else it is even number

//        for(int i = 1; i<=50; i++){
//            if((i & 1) == 0){
//                System.out.print(i + " ");
//            }
//        }



        // 4) cleanest and widely used method in real application
        // for(int i = 2; i<=50; i+=2){
        //            System.out.print(i + " ");
        //       }
    }
}
