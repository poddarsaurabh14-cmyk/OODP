
package Week2_workshop;

interface Q4Flyable {
    void fly();
}

class Q4Bird implements Q4Flyable {
    public void fly() {
        System.out.println("Bird can fly.");
    }
}

class Q4Animal {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends Q4Animal implements Q4Flyable {
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class qno4 {
    public static void main(String[] args) {

        Eagle obj = new Eagle();

        obj.eat();
        obj.fly();
    }
}
