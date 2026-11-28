import java.util.GregorianCalendar;

class GregorianDemo {
    public static void main(String[] args) {
        GregorianCalendar gc = new GregorianCalendar();

        System.out.println("Year: " + gc.get(GregorianCalendar.YEAR));
        System.out.println("Month: " + (gc.get(GregorianCalendar.MONTH) + 1));
        System.out.println("Date: " + gc.get(GregorianCalendar.DATE));
        System.out.println("Day: " + gc.get(GregorianCalendar.DAY_OF_WEEK));
        System.out.println("Hour: " + gc.get(GregorianCalendar.HOUR));
        System.out.println("Minute: " + gc.get(GregorianCalendar.MINUTE));
        System.out.println("Leap Year: " +
            gc.isLeapYear(gc.get(GregorianCalendar.YEAR)));
    }
}