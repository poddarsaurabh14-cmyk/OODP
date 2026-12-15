
package Week2_workshop;

class Q6Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Q6Car extends Q6Vehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class qno6 {
    public static void main(String[] args) {
        Q6Car obj = new Q6Car();
        obj.start();
    }
}
