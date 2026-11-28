interface A {
    void show();
}

interface B extends A {
    void display();
}

class Demo implements B {
    public void show() {
        System.out.println("This is Interface A");
    }

    public void display() {
        System.out.println("This is Interface B");
    }

    public static void main(String[] args) {
        Demo d = new Demo();
        d.show();
        d.display();
    }
}