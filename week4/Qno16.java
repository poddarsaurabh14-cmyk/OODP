package week4;

public class Qno16 {


    static void checkNumber() {
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Exception caught in method.");
            throw e;
        }
    }

    public static void main(String[] args) {

        try {
            checkNumber();

        } catch (ArithmeticException e) {
            System.out.println("Exception rethrown and handled in main.");
        }
    }
}

	

