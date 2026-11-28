class MultipleCatch {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0;
            int result = a / b;

            int arr[] = {10, 20, 30};
            System.out.println(arr[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception Occurred.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception Occurred.");
        }
        catch (Exception e) {
            System.out.println("Exception Occurred.");
        }
    }
}