package week4;

import java.io.FileReader;
import java.io.IOException;



public class Qno13 {



public class Question13 {
    public static void main(String[] args) {

        try (FileReader reader = new FileReader("test.txt")) {

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }

        System.out.println("\nFile closed automatically.");
    }
}

	
}
