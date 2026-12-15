
package sem3week1_workshop;

public class qno12 {

    public static class Rectangle {

        double width;
        double height;

        // Constructor
        Rectangle(double width, double height) {

            this.width = width;
            this.height = height;

        }

        // Override toString()
        @Override
        public String toString() {

            return "Rectangle Width: " + width +
                   ", Rectangle Height: " + height;

        }
    }

    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle(10.5, 5.5);

        System.out.println(rectangle1);

    }
}
