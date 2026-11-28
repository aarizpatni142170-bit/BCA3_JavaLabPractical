class ThreadDemo extends Thread {
    public void run() {
        System.out.println("Thread Name: " + getName());
        System.out.println("Thread Priority: " + getPriority());
    }

    public static void main(String[] args) {
        ThreadDemo t = new ThreadDemo();

        t.setName("MyThread");
        t.setPriority(8);

        t.start();
    }
}