class Vehicle {
    void start() {
        System.out.println("Vehicle starts with a key");
    }
}

class Car extends Vehicle {
    void driveCar() {
        System.out.println("Car is running on the road");
    }
}

class Bike extends Vehicle {
    void rideBike() {
        System.out.println("Bike is moving on the road");
    }
}

class HierarchicalDemo {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();

        c.start();
        c.driveCar();

        b.start();
        b.rideBike();
    }
}
