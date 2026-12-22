package week4;

class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}

public class Qno18 {


    static void validateAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Person must be 18 or older.");
        }

        System.out.println("Person is eligible.");
    }

    public static void main(String[] args) {

        try {
            validateAge(16);

        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



