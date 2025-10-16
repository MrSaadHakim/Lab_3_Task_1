import java.util.Scanner;

public class SimpleCalculatorSaad {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        float firstNumberGiven = input.nextFloat();

        System.out.print("Enter second number: ");
        float secondNumberGiven = input.nextFloat();

        float sum = firstNumberGiven + secondNumberGiven;
        float difference = firstNumberGiven - secondNumberGiven;
        float product = firstNumberGiven * secondNumberGiven;
        float quotient = firstNumberGiven / secondNumberGiven;

        System.out.printf("Sum: %.2f%n", sum);
        System.out.printf("Difference: %.2f%n", difference);
        System.out.printf("Product: %.2f%n", product);
        System.out.printf("Quotient: %.2f%n", quotient);

        input.close();
    }
}
