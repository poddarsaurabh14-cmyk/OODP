package week4;

import java.io.FileReader;
import java.io.IOException;

public class Qno5 {

    public static void main(String[] args) {

        // Checked Exception
        try {
            FileReader file = new FileReader("test.txt");
            file.close();
        } catch (IOException e) {
            System.out.println("Checked Exception: File error");
        }

        // Unchecked Exception
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Division by zero");
        }
    }
}


