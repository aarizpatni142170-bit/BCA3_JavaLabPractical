abstract class Employee {
    abstract void salary();
}

class Manager extends Employee {
    void salary() {
        System.out.println("Manager salary is 50000");
    }
}

class AbstractOverriding {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.salary();
    }
}