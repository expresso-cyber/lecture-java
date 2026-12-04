package if_else_ladder_questions.package1;

public class Q04_CheckNumber_Is_DivisibleByBoth5And11 {
    public static void main(String[] args){
        //  Write a program to check whether a number is divisible by 5 and 11 or not
        int n = 55;

        // checking whether the given number is completely divisible y 5 and 11 both
        if(n%5==0 && n%11==0){
            System.out.println(n + " is divisible by both 5 and 11");
        } else{
            System.out.println(n + " is not divisible by both numbers");
        }
    }
}
