import java.util.Scanner;

public class Activity2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CINEMA TICKET SYSTEM ===");
        System.out.println("Select Format (1: REGULAR, 2: 3D, 3: IMAX): ");
        int formatChoice = scanner.nextInt();

        System.out.println("Enter Screening Hour (24-Hour Format, e.g., 18): ");
        int hour = scanner.nextInt();

        System.out.println();

        String formatName;
        double basePrice;

        switch (formatChoice) {
            case 1:
                formatName = "REGULAR";
                basePrice = 350.00;
                break;

            case 2:
                formatName = "3D";
                basePrice = 400.00;
                break;

            case 3:
                formatName = "IMAX";
                basePrice = 450.00;
                break;

            default:
                System.out.println("Invalid format selected.");
                scanner.close();
                return;
        }

        double peakHourFee = 0.0;

        if (hour >= 17 && hour <= 20) {
            peakHourFee = 50.00;
        }

        double totalCost = basePrice + peakHourFee;

        System.out.println("--- TICKET BREAKDOWN ---");
        System.out.println("Screening Format: " + formatName);
        System.out.printf("Base Ticket Price: PHP %.2f%n", basePrice);
        System.out.printf("Peak Hour Fee:     PHP %.2f%n", peakHourFee);
        System.out.println("-------------------------");
        System.out.printf("TOTAL TICKET COST: PHP %.2f%n", totalCost);
        System.out.println("STATUS:            SEAT RESERVED");

        scanner.close();
    }
}

