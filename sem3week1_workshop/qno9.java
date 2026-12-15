package sem3week1_workshop;

import java.util.Scanner;

public class qno9 {



	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter radius: ");
	        double radius = sc.nextDouble();

	        double area = Math.PI * radius * radius;

	        System.out.println("Area of circle = " + area);

	        sc.close();

	    }
	}
	

