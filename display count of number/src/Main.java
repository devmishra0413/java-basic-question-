import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int apositive = 0;
        int anegative = 0;
        int azeroes = 0;

        while (true) {
            System.out.print("Enter a number (or type 'done' to finish): ");
            String a = sc.next();

            if (a.equalsIgnoreCase("done")) {
                break;
            }

            try {
                double num = Double.parseDouble(a);
                if (num > 0) {
                    apositive += 1;
                } else if (num < 0) {
                    anegative += 1;
                } else {
                    azeroes += 1;
                }
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid number. Please try again.");
            }
        }

        System.out.println("\nSummary:");
        System.out.println("Positive numbers: " + apositive);
        System.out.println("Negative numbers: " + anegative);
        System.out.println("Zeros: " + azeroes);

        sc.close();
    }
}
