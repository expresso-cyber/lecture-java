package collections.queue;

import java.util.Arrays;
import java.util.Stack;

public class questions {
    public static void main(String[] args) {
        String str = "234+-";
        System.out.println(solvePattern(str));
    }

    static int solvePattern(String str){
        Stack<Integer> stack = new Stack<>();

        for(char ch : str.toCharArray()) {
            if (Character.isDigit(ch)) {
                stack.push(Integer.parseInt(String.valueOf(ch)));
            } else{
                int num1 = stack.pop();
                int num2 = stack.pop();
                if (ch == '+') {
                    stack.push(num2+num1);
                } else if(ch == '-'){
                    stack.push(num2-num1);
                } else if(ch == '*'){
                    stack.push(num2*num1);
                } else if(ch == '/'){
                    stack.push(num2/num1);
                }
            }
        }
        return stack.peek();
    }
}
