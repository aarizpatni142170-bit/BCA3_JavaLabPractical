interface Vehicle {
    void start();
}

class Car implements Vehicle {
    public void start() {
        System.out.println("Rain is Raining");
    }
}

class InterfaceDemo {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}