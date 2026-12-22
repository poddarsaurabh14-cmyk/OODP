package week4;

import java.io.FileReader;
import java.io.IOException;


public class Qno21 {

    public static void main(String[] args) {

        FileReader reader = null;

        try {
            reader = new FileReader("test.txt");

            System.out.println("File opened successfully.");

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());

        } finally {

            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("\nFile closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Error closing file.");
            }
        }
    }
}

	
	

