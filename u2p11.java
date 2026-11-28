class Student {
    private String name;
    private int age;

    public void setData(String n, int a) {
        name = n;
        age = a;
    }

    public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}

class EncapsulationDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.setData("Aariz", 20);
        s.display();
    }
}