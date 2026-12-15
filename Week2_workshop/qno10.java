
package Week2_workshop;

interface Q10Swimable {
    void swim();
}

interface Q10Flyable {
    void fly();
}

class Q10Duck implements Q10Swimable, Q10Flyable {

    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class qno10 {
    public static void main(String[] args) {
        Q10Duck obj = new Q10Duck();

        obj.swim();
        obj.fly();
    }
}
