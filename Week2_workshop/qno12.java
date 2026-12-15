
package Week2_workshop;

interface Q12A {
    default void show() {
        System.out.println("Default method from A");
    }
}

interface Q12B {
    default void show() {
        System.out.println("Default method from B");
    }
}

class Q12C implements Q12A, Q12B {

    @Override
    public void show() {
        Q12A.super.show();
        Q12B.super.show();

        System.out.println("Conflict resolved in C");
    }
}

public class qno12 {
    public static void main(String[] args) {
        Q12C obj = new Q12C();
        obj.show();
    }
}
