class Person {
    void display() {
        System.out.println("This is parent class");
    }
}

class Student extends Person {
    void show() {
        System.out.println("This is child class");
    }
}

class InheritanceDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
        s.show();
    }
}