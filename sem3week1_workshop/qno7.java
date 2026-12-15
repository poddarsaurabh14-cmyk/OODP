package sem3week1_workshop;

import java.util.Scanner;

public class qno7 {

	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter principal amount: ");
	        double principal = sc.nextDouble();

	        System.out.print("Enter rate of interest: ");
	        double rate = sc.nextDouble();

	        System.out.print("Enter time period: ");
	        double time = sc.nextDouble();

	        double interest = (principal * rate * time) / 100;

	        System.out.println("Simple Interest = " + interest);

	        sc.close();

	    }
	}
