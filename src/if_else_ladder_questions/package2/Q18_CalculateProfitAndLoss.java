package if_else_ladder_questions.package2;

import java.util.Scanner;

public class Q18_CalculateProfitAndLoss {
    public static void main(String[] args){
        // Write a program to calculate profit or loss

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cost price of goods: ");
        double cp = sc.nextDouble();

        System.out.print("Enter Selling price of goods: ");
        double sp = sc.nextDouble();

        boolean isProfit = sp>cp;

        if(cp>0 && sp>0){
            if(cp==sp){
                System.out.println("No profit! No Loss!");
            } else if(isProfit){
                double profit = sp - cp;
                double profitPercentage = (profit/cp) * 100;
                System.out.println("Profit: " + profit);
                System.out.println("Profit percentage: " + profitPercentage + "%");
            } else{
                double loss = cp - sp;
                double lossPercentage = (loss/cp) * 100;
                System.out.println("Loss: " + loss);
                System.out.println("Loss percentage: " + lossPercentage + "%");
            }
        } else{
            System.out.println("Invalid goods price! Cost Price and Selling Price should be greater than 0");
        }

        sc.close();

    }
}
