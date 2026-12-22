package week4;

public class Qno24 {



    public static void main(String[] args) {

        int a = 20;
        int b = 0;

        System.out.println("Program started.");

        try {
            int result = a / b;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        System.out.println("Program continues running.");
        System.out.println("Program completed successfully.");
    }
}

	

