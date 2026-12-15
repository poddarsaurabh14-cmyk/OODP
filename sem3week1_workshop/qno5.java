package sem3week1_workshop;

import java.util.Scanner;


public class qno5 {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter the side of square: ");
	        double side = sc.nextDouble();

	        double area = side * side;

	        System.out.println("Area of square = " + area);

	        sc.close();

	    }
	}

