class College {
    void collegeInfo() {
        System.out.println("Welcome to Marwadi University");
    }
}

class Department extends College {
    void departmentInfo() {
        System.out.println("This is BCA Department");
    }
}

class Student extends Department {
    void studentInfo() {
        System.out.println("Student is studying in BCA");
    }
}

class MultilevelDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.collegeInfo();
        s.departmentInfo();
        s.studentInfo();
    }
}