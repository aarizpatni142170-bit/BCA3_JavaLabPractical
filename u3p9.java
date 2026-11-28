class ExceptionChaining {
    public static void main(String[] args) {
        try {
            try {
                int age = -5;
                if (age < 0) {
                    throw new IllegalArgumentException("Invalid age");
                }
            }
            catch (IllegalArgumentException e) {
                throw new Exception("Age verification failed", e);
            }
        }
        catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}