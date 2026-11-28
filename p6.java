import java.util.Scanner;

class TenNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String names[] = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        System.out.println("\nList of 10 Names:");

        for (int i = 0; i < 10; i++) {
            System.out.println(names[i]);
        }

        sc.close();
    }
}