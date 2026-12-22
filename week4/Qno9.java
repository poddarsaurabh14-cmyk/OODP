package week4;

public class Qno9 {



    public static void main(String[] args) {

        int age = 15;

        try {
            if (age < 18) {
                throw new IllegalArgumentException("Invalid age!");
            }

            System.out.println("Valid age.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}


