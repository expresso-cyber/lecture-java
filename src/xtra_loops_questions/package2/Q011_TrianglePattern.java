package xtra_loops_questions.package2;

public class Q011_TrianglePattern {
    public static void main(String[] args) {
        // Exercise 21: Right Triangle Pattern
        //Practice Problem: Use nested loops to print a right-angled triangle of stars (*).
        //Exercise purpose: To introduce nested loops, where an outer loop controls the rows and an inner loop controls what gets printed within each row.
        //Given Input: rows = 5
        //Expected Output:
        //*
        //**
        //***
        //****
        //*****

        // growing rows of 10-star blocks
        int rows = 10;
        String block = "********** ";

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(block);
            }
            System.out.println();
        }


        // an inverted triangle starting with 10 single stars and shrinking to 1
//        int n = 1;
//        for(int i=10;i>=n;i--){
//            for(int j=1; j<=i; j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

    }
}
