package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q19_CalculatePercentageAndGrade {
    public static void main(String[] args){
        // Write a program to input marks of five subjects Physics, Chemistry, Biology, Mathematics and Computer. Calculate percentage and grade according to following:
        //Percentage >= 90% : Grade A //Percentage >= 80% : Grade B
        //Percentage >= 70% : Grade C //Percentage >= 60% : Grade D
        //Percentage >= 40% : Grade E //Percentage < 40% : Grade F

        Scanner sc = new Scanner(System.in);

        System.out.print("Physics Marks: ");
        double s1 = sc.nextDouble();

        System.out.print("Chemistry Marks: ");
        double s2 = sc.nextDouble();

        System.out.print("Biology Marks: ");
        double s3 = sc.nextDouble();

        System.out.print("Mathematics Marks: ");
        double s4 = sc.nextDouble();

        System.out.print("Computer Marks: ");
        double s5 = sc.nextDouble();

        double totalMarksObtained = s1+s2+s3+s4+s5;

        double percent = (totalMarksObtained/500) * 100;
        char grade = 'A';

        //Percentage >= 90% : Grade A //Percentage >= 80% : Grade B
        //Percentage >= 70% : Grade C //Percentage >= 60% : Grade D
        //Percentage >= 40% : Grade E //Percentage < 40% : Grade F
        if(percent>=90){
            grade = 'A';
        } else if(percent>=80){
            grade = 'B';
        } else if(percent>=70){
            grade = 'C';
        } else if(percent>=60){
            grade = 'D';
        } else if(percent>=40){
            grade = 'E';
        } else if(percent<40){
            grade = 'F';
        }

        System.out.println("Percentage is: " + percent + "\nGrade is: " + grade);

        sc.close();

    }
}
