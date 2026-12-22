package week4;


class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}


public class Qno23 {



    static void validate(int age, int marks)
            throws InvalidAgeException, InvalidMarksException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100.");
        }

        System.out.println("Student details are valid.");
    }

    public static void main(String[] args) {

        try {
            validate(20, 120);

        } catch (InvalidAgeException e) {
            System.out.println("Age Error: " + e.getMessage());

        } catch (InvalidMarksException e) {
            System.out.println("Marks Error: " + e.getMessage());
        }
    }
}

	

