package week4;

public class Qno12 {


    static int showResult() {
        try {
            System.out.println("Inside try block");
            return 10;

        } catch (Exception e) {
            System.out.println("Inside catch block");
            return 0;

        } finally {
            System.out.println("Finally block executed.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Returned value: " + showResult());
    }
}


