
package Week2_workshop;

class Q5Animal {
    Q5Animal() {
        System.out.println("Animal created");
    }
}

class Q5Dog extends Q5Animal {
    Q5Dog() {
        super();
        System.out.println("Dog created");
    }
}

public class qno5 {
    public static void main(String[] args) {
        Q5Dog obj = new Q5Dog();
    }
}
