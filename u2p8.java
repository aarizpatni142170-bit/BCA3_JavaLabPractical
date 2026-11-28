interface A {
    void show();
}

interface B {
    void display();
}

class Demo implements A, B {
    public void show() {
        System.out.println("This is first interface");
    }

    public void display() {
        System.out.println("This is second interface");
    }
}

class MultipleInheritance {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.show();
        d.display();
    }
}