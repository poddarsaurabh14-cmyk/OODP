
package Week2_workshop;

interface Q9Runnable {
    void run();
}

class Q9Car implements Q9Runnable {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class qno9 {
    public static void main(String[] args) {
        Q9Car obj = new Q9Car();
        obj.run();
    }
}
