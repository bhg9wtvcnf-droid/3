import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {

    private final List<Vehicle> vehicles = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Choose option: ");

            switch (choice) {
                case 1:
                    printAllVehicles();
                    break;
                case 2:
                    addNewCar();
                    break;
                case 3:
                    addNewBus();
                    break;
                case 4:
                    showTotalYearlyInsuranceFees();
                    break;
                case 5:
                    showVehiclesOlderThanNYears();
                    break;
                case 6:
                    performServiceForAllVehicles();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("Fleet Management System");
        System.out.println("1. Print all vehicles");
        System.out.println("2. Add new car");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total yearly insurance fees");
        System.out.println("5. Show vehicles older than N years");
        System.out.println("6. Perform service for all vehicles");
        System.out.println("7. Quit");
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    private void addNewCar() {
        try {
            String model = readString("Model: ");
            int year = readInt("Year: ");
            double basePrice = readDouble("Base price: ");
            int doors = readInt("Number of doors: ");

            Car car = new Car(model, year, basePrice, doors);
            vehicles.add(car);
            System.out.println("Car added: " + car);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addNewBus() {
        try {
            String model = readString("Model: ");
            int year = readInt("Year: ");
            double basePrice = readDouble("Base price: ");
            int cap = readInt("Passenger capacity: ");

            Bus bus = new Bus(model, year, basePrice, cap);
            vehicles.add(bus);
            System.out.println("Bus added: " + bus);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showTotalYearlyInsuranceFees() {
        double total = 0.0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total yearly insurance fees: " + total);
    }

    private void showVehiclesOlderThanNYears() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }

        int currentYear = readInt("Current year: ");
        int n = readInt("N (years): ");

        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicles older than " + n + " years.");
        }
    }

    private void performServiceForAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }

        for (Vehicle v : vehicles) {
            // Polymorphism: Car/Bus performService() is called at runtime
            if (v instanceof Servicable) {
                Servicable s = (Servicable) v;
                s.performService();
                System.out.println("Service interval: " + s.getServiceIntervalKm() + " km");
            }
        }
    }

    // -------- Input helpers --------
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line != null && !line.trim().isEmpty()) {
                return line.trim();
            }
            System.out.println("Input cannot be empty.");
        }
    }
}
