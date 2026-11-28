import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class DateFormatDemo {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();

        System.out.println("Default Date: " + date);
        System.out.println("DD-MM-YYYY: " +
            date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));

        System.out.println("MM/DD/YYYY: " +
            date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));

        System.out.println("DD-MMM-YYYY: " +
            date.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy")));
    }
}