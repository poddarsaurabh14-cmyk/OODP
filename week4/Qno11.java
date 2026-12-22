package week4;

public class Qno11 {
	


    public static void main(String[] args) {

        try {
            int result = 10 / 2;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Exception occurred.");

        } finally {
            System.out.println("Finally block executed.");
        }
    }
}



