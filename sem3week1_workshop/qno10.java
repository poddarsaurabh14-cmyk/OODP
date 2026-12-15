package sem3week1_workshop;

import java.util.Scanner;

public class qno10 {

	



	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter quantity: ");
	        int quantity = sc.nextInt();

	        System.out.print("Enter price per item: ");
	        double price = sc.nextDouble();

	        double totalCost = quantity * price;

	        System.out.println("Total Cost = " + totalCost);

	        sc.close();

	    }
	}
	

