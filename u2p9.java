class Bank {
    void interest() {
        System.out.println("Bank provides basic interest");
    }
}

class SBI extends Bank {
    void interest() {
        System.out.println("SBI provides 7 percent interest");
    }
}

class OverridingDemo {
    public static void main(String[] args) {
        SBI s = new SBI();
        s.interest();
    }
}