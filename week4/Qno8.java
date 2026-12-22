package week4;

public class Qno8 {
	

    public static void main(String[] args) {

        try {
            System.out.println("Outer try block");

            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: Division by zero");
            }

            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Invalid array index");
        }
    }
}



