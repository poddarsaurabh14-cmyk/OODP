
package Week2_workshop;

abstract class Q7Shape {
    abstract double area();
}

class Q7Circle extends Q7Shape {
    double radius = 5;

    double area() {
        return 3.14 * radius * radius;
    }
}

class Q7Rectangle extends Q7Shape {
    double length = 10;
    double width = 5;

    double area() {
        return length * width;
    }
}

public class qno7 {
    public static void main(String[] args) {
        Q7Circle c = new Q7Circle();
        Q7Rectangle r = new Q7Rectangle();

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());
    }
}
