package week4;

public class Qno20 {



    static void divide() throws Exception {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            throw new Exception("Calculation failed.", e);
        }
    }

    public static void main(String[] args) {

        try {
            divide();

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Original cause: " + e.getCause());
        }
    }
}


