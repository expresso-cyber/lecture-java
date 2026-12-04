package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q21_CalculateTotalElectricityBill {
    public static void main(String[] args){
        //  Write a program to input electricity unit charges and calculate total electricity bill according to the given condition:
        // For first 50 units Rs. 0.50/unit
        // For next 150 units Rs. 0.75/unit
        // For next 250 units Rs. 1.20/unit
        // For unit above 250 Rs. 1.50/unit
        // An additional surcharge of 20% is added to the bill

        Scanner sc = new Scanner(System.in);

        int unit = sc.nextInt();
        double totalBill = 0;
        boolean validUnit = unit>0;

        if(!validUnit){
            System.out.println("Units must be greater than zero.");
        } else if(unit<=50){
            totalBill = 0.50 * unit;
        } else if(unit<=200){
            totalBill = (0.50 * 50) + ((unit - 50) * 0.75);
        } else if(unit<=450){
            totalBill = (0.50 * 50) + (0.75 * 150) + ((unit - 200) * 1.2);
        } else{
            totalBill = (0.50 * 50) + (0.75 * 150) + (1.2 * 250) + ((unit - 450) * 1.5);
        }

        if(validUnit){
            totalBill += totalBill*0.2;
            System.out.println("Total bill is: " + totalBill);
        }

        sc.close();
    }
}
