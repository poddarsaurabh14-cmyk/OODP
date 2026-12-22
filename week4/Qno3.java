package week4;

public class Qno3 {

    public static void main(String[] args) {

        /*
         * Object
         *   |
         * Throwable
         *   |
         *   |---- Error
         *   |       |---- StackOverflowError
         *   |       |---- OutOfMemoryError
         *   |
         *   |---- Exception
         *           |
         *           |---- IOException (Checked)
         *           |---- SQLException (Checked)
         *           |---- RuntimeException (Unchecked)
         *                    |---- ArithmeticException
         *                    |---- NullPointerException
         *                    |---- ArrayIndexOutOfBoundsException
         *                    |---- NumberFormatException
         */

        try {
            int number = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("RuntimeException example");
        }

        System.out.println("Exception hierarchy demonstrated.");
    }


}
