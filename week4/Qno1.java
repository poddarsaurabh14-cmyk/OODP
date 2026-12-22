package week4;

public class Qno1 {

	public static void main(String[] args) {

        // Exception example
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e);
        }

        // Error example
        try {
            causeError();
        } catch (StackOverflowError e) {
            System.out.println("Error caught: StackOverflowError");
        }
    }

    static void causeError() {
        causeError();
    }
}

