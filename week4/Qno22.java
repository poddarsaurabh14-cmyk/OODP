package week4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Qno22 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter filename: ");
            String filename = sc.nextLine();

            File file = new File(filename);
            Scanner reader = new Scanner(file);

            System.out.println("File content:");

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");

        } finally {
            sc.close();
        }
    }
}

	


