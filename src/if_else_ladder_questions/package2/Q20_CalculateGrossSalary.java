package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q20_CalculateGrossSalary {
    public static void main(String[] args){
        // Write a program to input basic salary of an employee and calculate its Gross salary according to following:
        // Basic Salary <= 10000 : HRA = 20%, DA = 80%
        // Basic Salary <= 20000 : HRA = 25%, DA = 90%
        // Basic Salary > 20000 : HRA = 30%, DA = 95%

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your basic salary: ");
        int salary = sc.nextInt();

        // formula = salary + HRA + DA
        double grossSalary = 0;
        boolean validSalary = salary>0;

        if(!validSalary){
            System.out.println("Salary should be greater than 0");
        }else if(salary<=10000){
            grossSalary = salary + (salary*0.2) + (salary*0.80);
        } else if(salary<=20000){
            grossSalary = salary + (salary*0.25) + (salary*0.90);
        } else{
            grossSalary = salary + (salary*0.30) + (salary*0.95);
        }

        if(validSalary){
            System.out.println(grossSalary);
        }


        sc.close();

    }
}
