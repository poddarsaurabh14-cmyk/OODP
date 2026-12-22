package week4;

import java.util.Scanner;


public class Qno19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");

            int age = Integer.parseInt(sc.nextLine());

            if (age < 0) {
                System.out.println("Age cannot be negative.");
            } else {
                System.out.println("Your age is: " + age);
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");

        } finally {
            sc.close();
        }
    }
}


