package sem3week1_workshop;

import java.util.Scanner;

public class qno6 {
	

	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter temperature in Celsius: ");
	        double celsius = sc.nextDouble();

	        double fahrenheit = celsius * 9 / 5 + 32;

	        System.out.println("Temperature in Fahrenheit = " + fahrenheit);

	        sc.close();

	    }
	}

