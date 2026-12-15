package sem3week1_workshop;

public class qno4 {
	
	    public static void main(String[] args) {

	        double a = 5;
	        double b = 6;
	        double c = 7;

	        double s = (a + b + c) / 2;

	        double area = Math.sqrt(s * (s-a) * (s-b) * (s-c));

	        System.out.println("Semi-perimeter = " + s);
	        System.out.println("Area of triangle = " + area);

	    }
	}

