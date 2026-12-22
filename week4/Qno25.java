package week4;

public class Qno25 {


    // throws declares an exception
    static void checkNumber(int number) throws Exception {

        if (number < 0) {
            // throw manually creates an exception
            throw new Exception("Negative number is not allowed.");
        }

        System.out.println("Number is valid.");
    }

    public static void main(String[] args) {

        try {
            checkNumber(-5);

        } catch (Exception e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}

	

