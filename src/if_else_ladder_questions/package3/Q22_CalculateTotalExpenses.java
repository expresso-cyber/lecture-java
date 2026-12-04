package if_else_ladder_questions.package3;

import java.util.Scanner;

public class Q22_CalculateTotalExpenses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter unit price: ");
        double price = sc.nextDouble();

        double subtotal = quantity * price;
        double discount = 0;

        if (quantity > 100) {
            discount = subtotal * 0.10;
        }

        double finalAmount = subtotal - discount;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final expenses: " + finalAmount);

        sc.close();
    }
}