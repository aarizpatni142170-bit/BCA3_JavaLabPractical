interface Animal {
    void sound();
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Milk is White");
    }
}

class InterfaceDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}