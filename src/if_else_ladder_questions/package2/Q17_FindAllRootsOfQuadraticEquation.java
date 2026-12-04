package if_else_ladder_questions.package2;

public class Q17_FindAllRootsOfQuadraticEquation {
    public static void main(String[] args) {
        // Write a program to find all roots of a quadratic equation

        int a = 1;
        int b = 4;
        int c = 3;

        // calculating discriminant
        double discriminant = Math.pow(b,2) - (4*a*c);
        // check if the roots are real numbers
        if(discriminant >= 0){
            double x1 = (-b + Math.sqrt(discriminant)) / (2*a);
            double x2 = (-b - Math.sqrt(discriminant)) / (2*a);

            System.out.println("First value of x: " + x1);
            System.out.println("Second value of x: " + x2);
        } else{
            System.out.println("The equation has complex/imaginary roots.");
        }




    }
}
