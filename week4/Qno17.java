package week4;

class MyCheckedException extends Exception {
    MyCheckedException(String message) {
        super(message);
    }
}


public class Qno17 {

    static void checkAge(int age) throws MyCheckedException {

        if (age < 18) {
            throw new MyCheckedException("Age must be 18 or above.");
        }

        System.out.println("Age is valid.");
    }

    public static void main(String[] args) {

        try {
            checkAge(15);

        } catch (MyCheckedException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }

        // Unchecked exception example
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }
    }
}

	

