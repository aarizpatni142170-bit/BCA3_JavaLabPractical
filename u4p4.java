class MyThread {
    synchronized void display(String name) {
        System.out.println(name + " is running.");
    }
}

class ThreadDemo extends Thread {
    MyThread obj;
    String name;

    ThreadDemo(MyThread obj, String name) {
        this.obj = obj;
        this.name = name;
    }

    public void run() {
        obj.display(name);
    }

    public static void main(String[] args) {
        MyThread obj = new MyThread();

        ThreadDemo t1 = new ThreadDemo(obj, "Thread 1");
        ThreadDemo t2 = new ThreadDemo(obj, "Thread 2");

        t1.start();
        t2.start();
    }
}
