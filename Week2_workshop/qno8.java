
package Week2_workshop;

abstract class Q8Appliance {
    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class Q8WashingMachine extends Q8Appliance {
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class qno8 {
    public static void main(String[] args) {
        Q8WashingMachine obj = new Q8WashingMachine();

        obj.turnOn();
        obj.operate();
    }
}
