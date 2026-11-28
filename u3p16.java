import java.time.LocalDateTime;

class DateTimeDemo {
    public static void main(String[] args) {
        LocalDateTime date = LocalDateTime.now();

        System.out.println("Current Date: " + date);
        System.out.println("After Adding 5 Days: " + date.plusDays(5));
        System.out.println("After Subtracting 2 Days: " + date.minusDays(2));
        System.out.println("After Adding 2 Months: " + date.plusMonths(2));
        System.out.println("After Subtracting 1 Month: " + date.minusMonths(1));
    }
}