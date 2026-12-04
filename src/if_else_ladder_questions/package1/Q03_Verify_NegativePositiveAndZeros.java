package if_else_ladder_questions.package1;

public class Q03_Verify_NegativePositiveAndZeros {
    public static void main(String[] args) {
        //  Write a program to check whether a number is negative, positive or zero

        long n = -1;

        if(n==0){
            System.out.println("Zero");
        } else if(n<0){
            System.out.println(n + " is Negative number");
        } else {
            System.out.println(n + " is Positive number");
        }
    }
}
