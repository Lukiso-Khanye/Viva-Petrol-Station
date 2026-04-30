package application;

// FuelAdminApp.java
import java.util.List;
import java.util.Scanner;

public class FuelAdminApp {
    private static Scanner scanner = new Scanner(System.in);
    private static User currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("=== FUEL ADMINISTRATION APP ===");
        
        // Initialize database
        DatabaseConnection.initializeDatabase();
        
        // Main menu
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                if (currentUser.isAdmin()) {
                    showAdminMenu();
                } else {
                    showCustomerMenu();
                }
            }
        }
    }
    
    private static void showLoginMenu() {
        System.out.println("\n=== LOGIN ===");
        System.out.println("1. Login");
        System.out.println("2. Register as Customer");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("Thank you for using Fuel Admin App!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        currentUser = AuthService.login(username, password);
        
        if (currentUser != null) {
            System.out.println("Login successful! Welcome " + currentUser.getUsername());
        } else {
            System.out.println("Invalid credentials!");
        }
    }
    
    private static void register() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        if (AuthService.registerCustomer(username, password, phone)) {
            System.out.println("Registration successful! You can now login.");
        } else {
            System.out.println("Registration failed! Username might be taken.");
        }
    }
    
    private static void showCustomerMenu() {
        System.out.println("\n=== CUSTOMER DASHBOARD ===");
        System.out.println("1. Request Fuel");
        System.out.println("2. View My Requests");
        System.out.println("3. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                requestFuel();
                break;
            case 2:
                viewMyRequests();
                break;
            case 3:
                currentUser = null;
                System.out.println("Logged out successfully!");
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void showAdminMenu() {
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("1.5.1 Approve Fuel Requests");
        System.out.println("1.5.2 View All Fuel Requests History");
        System.out.println("1.5.3 Total Money Collected");
        System.out.println("1.5.4 Customer Transaction Summary");
        System.out.println("1.5.5 Profit Summary");
        System.out.println("6. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                approveRequests();
                break;
            case 2:
                viewAllRequests();
                break;
            case 3:
                showTotalMoney();
                break;
            case 4:
                showCustomerSummary();
                break;
            case 5:
                showProfitSummary();
                break;
            case 6:
                currentUser = null;
                System.out.println("Logged out successfully!");
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void requestFuel() {
        System.out.println("\n=== NEW FUEL REQUEST ===");
        System.out.print("Customer Name: ");
        String customerName = scanner.nextLine();
        System.out.print("Vehicle Model: ");
        String vehicleModel = scanner.nextLine();
        System.out.print("Vehicle Year: ");
        String vehicleYear = scanner.nextLine();
        System.out.print("License Plate: ");
        String licensePlate = scanner.nextLine();
        System.out.print("Fuel Type (petrol/diesel): ");
        String fuelType = scanner.nextLine();
        System.out.print("Fuel Amount (L): ");
        double fuelAmount = scanner.nextDouble();
        System.out.print("Total Amount: R");
        double totalAmount = scanner.nextDouble();
        scanner.nextLine();
        
        // Calculate price based on fuel type (simplified)
        double pricePerLiter = fuelType.equalsIgnoreCase("petrol") ? 16.87 : 15.50;
        double calculatedAmount = fuelAmount * pricePerLiter;
        
        System.out.printf("Calculated amount: R%.2f%n", calculatedAmount);
        System.out.print("Confirm request? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            FuelRequest request = new FuelRequest(
                currentUser.getId(),
                customerName,
                vehicleModel,
                vehicleYear,
                licensePlate,
                fuelType,
                fuelAmount,
                calculatedAmount
            );
            
            if (FuelService.createFuelRequest(request)) {
                System.out.println("Fuel request submitted successfully!");
                System.out.println("SMS notifications have been sent.");
            } else {
                System.out.println("Failed to submit fuel request!");
            }
        }
    }
    
    private static void viewMyRequests() {
        System.out.println("\n=== MY FUEL REQUESTS ===");
        List<FuelRequest> allRequests = FuelService.getAllFuelRequests();
        
        boolean hasRequests = false;
        for (FuelRequest request : allRequests) {
            if (request.getUserId() == currentUser.getId()) {
                System.out.printf("ID: %d | %s | %s | %.1fL | R%.2f | %s | %s%n",
                    request.getId(),
                    request.getVehicleModel(),
                    request.getFuelType(),
                    request.getFuelAmount(),
                    request.getTotalAmount(),
                    request.getStatus(),
                    request.getRequestDate()
                );
                hasRequests = true;
            }
        }
        
        if (!hasRequests) {
            System.out.println("No fuel requests found.");
        }
    }
    
    // 1.5.1 Approve Fuel Requests
    private static void approveRequests() {
        System.out.println("\n=== PENDING FUEL REQUESTS ===");
        List<FuelRequest> allRequests = FuelService.getAllFuelRequests();
        
        boolean hasPending = false;
        for (FuelRequest request : allRequests) {
            if (request.getStatus().equals("pending")) {
                System.out.printf("ID: %d | %s | %s %s | %.1fL %s | R%.2f | %s%n",
                    request.getId(),
                    request.getCustomerName(),
                    request.getVehicleModel(),
                    request.getVehicleYear(),
                    request.getFuelAmount(),
                    request.getFuelType(),
                    request.getTotalAmount(),
                    request.getRequestDate()
                );
                hasPending = true;
            }
        }
        
        if (!hasPending) {
            System.out.println("No pending requests.");
            return;
        }
        
        System.out.print("Enter request ID to approve: ");
        int requestId = scanner.nextInt();
        scanner.nextLine();
        
        if (FuelService.approveFuelRequest(requestId)) {
            System.out.println("Request approved successfully!");
        } else {
            System.out.println("Failed to approve request!");
        }
    }
    
    // 1.5.2 View All Fuel Requests History
    private static void viewAllRequests() {
        System.out.println("\n=== ALL FUEL REQUESTS HISTORY ===");
        List<FuelRequest> requests = FuelService.getAllFuelRequests();
        
        System.out.println("ID | Customer | Vehicle | Fuel | Amount | Status | Date");
        System.out.println("---|----------|---------|------|--------|--------|-----");
        
        for (FuelRequest request : requests) {
            System.out.printf("%d | %s | %s | %.1fL %s | R%.2f | %s | %s%n",
                request.getId(),
                request.getCustomerName(),
                request.getVehicleModel(),
                request.getFuelAmount(),
                request.getFuelType(),
                request.getTotalAmount(),
                request.getStatus(),
                request.getRequestDate()
            );
        }
    }
    
    // 1.5.3 Total Money Collected
    private static void showTotalMoney() {
        double total = FuelService.getTotalMoneyCollected();
        System.out.printf("\n=== TOTAL MONEY COLLECTED ===%n");
        System.out.printf("Total: R%.2f%n", total);
    }
    
    // 1.5.4 Customer Transaction Summary
    private static void showCustomerSummary() {
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        
        double total = FuelService.getCustomerTotal(customerName);
        System.out.printf("\n=== TRANSACTION SUMMARY FOR %s ===%n", customerName.toUpperCase());
        System.out.printf("Total spent: R%.2f%n", total);
    }
    
    // 1.5.5 Profit Summary
    private static void showProfitSummary() {
        double profit = FuelService.getTotalProfit();
        double totalSales = FuelService.getTotalMoneyCollected();
        
        System.out.println("\n=== PROFIT SUMMARY ===");
        System.out.printf("Total Sales: R%.2f%n", totalSales);
        System.out.printf("Estimated Profit (15%%): R%.2f%n", profit);
    }
}