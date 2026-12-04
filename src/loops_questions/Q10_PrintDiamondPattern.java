package loops_questions;

public class Q10_PrintDiamondPattern {
    public static void main(String[] args) {
        // Write a program that prints a diamond pattern of stars using nested loops.
                int n = 5;

                for (int i = 1; i <= n; i++) {
                    for (int s = 1; s <= n - i; s++) {
                        System.out.print(" ");
                    }
                    for (int j = 1; j <= i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }

                for (int i = n - 1; i >= 1; i--) {
                    for (int s = 1; s <= n - i; s++) {
                        System.out.print(" ");
                    }
                    for (int j = 1; j <= i; j++) {
                        System.out.print("* ");
                    }
                    System.out.println();
                }
            }
        }


