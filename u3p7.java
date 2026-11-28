class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}

class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            int balance = 500;

            if (balance < 1000) {
                throw new MyException("Insufficient balance.");
            }

            System.out.println("Transaction successful.");
        }
        catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}