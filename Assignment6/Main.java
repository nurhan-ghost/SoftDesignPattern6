package Assignment6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter driver name: ");
        String driverName = scanner.nextLine();

        F1Car car = new F1Car(driverName);

        System.out.println("\nChoose race strategy:");
        System.out.println("1 - Aggressive");
        System.out.println("2 - Balanced");
        System.out.println("3 - Worst");
        System.out.print("Your choice: ");
        int choice = scanner.nextInt();

        RaceStrategy strategy;
        switch (choice) {
            case 1:
                strategy = new AggressiveStrategy("Aggressive Strategy: pushing limits, early pit stops, max speed");
                break;
            case 2:
                strategy = new BalancedStrategy("Balanced Strategy: stable pace with controlled tire wear");
                break;
            case 3:
                strategy = new FerrariStrategy("Ferrari Strategy: saving fuel and tires, minimal risk");
                break;
            default:
                System.out.println("Invalid choice, using Balanced by default.");
                strategy = new BalancedStrategy("Balanced Strategy: stable pace with controlled tire wear");
        }

        car.setRaceStrategy(strategy);
        car.performRace();

        scanner.close();
    }
}

