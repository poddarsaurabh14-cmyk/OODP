
package Week2_workshop;

class Person {
    void displayInfo() {
        System.out.println("Person information displayed.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Role: Employee");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: Management");
    }
}

public class qno2 {
    public static void main(String[] args) {
        Manager obj = new Manager();

        obj.displayInfo();
        obj.displayRole();
        obj.displayDepartment();
    }
}
