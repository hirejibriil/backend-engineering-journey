import java.util.Scanner;

public class DeviceAnalyzer {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int totalPings = 0;

        System.out.println("Device Weekly Ping Analyzer");

        for (int day = 1; day <= 7; day++) {

            int pings;

            while (true) {
                System.out.print("Enter ping count for Day " + day + ": ");

                if (scanner.hasNextInt()) {
                    pings = scanner.nextInt();

                    if (pings >= 0) {
                        break;
                    } else {
                        System.out.println("Ping count cannot be negative.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next();
                }
            }

            totalPings += pings;
        }

        double average = totalPings / 7.0;

        System.out.println("Average weekly pings: " + average);

        if (average >= 1000) {
            System.out.println("Status: Healthy");
        } else if (average >= 500) {
            System.out.println("Status: Degraded");
        } else {
            System.out.println("Status: Offline");
        }

        scanner.close();
    }
}