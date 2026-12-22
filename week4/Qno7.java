package week4;

public class Qno7 {
	

    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};
            int result = numbers[5] / 0;

            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception caught.");

        } catch (Exception e) {
            System.out.println("General Exception caught.");
        }
    }
}



