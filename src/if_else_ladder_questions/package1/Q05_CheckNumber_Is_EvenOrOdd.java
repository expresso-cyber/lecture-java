package if_else_ladder_questions.package1;

public class Q05_CheckNumber_Is_EvenOrOdd {
    public static void main(String[] args){
        // Write a program to check whether a number is even or odd

        int n = 22;

        // checking whether the given number completely divides by 2, if true then it is even number else odd number
        if(n%2==0){
            System.out.println(n + " is even number");
        } else{
            System.out.println(n + " is odd number");
        }
    }
}
