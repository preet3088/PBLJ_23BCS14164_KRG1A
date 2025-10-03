import java.util.*;

class EmployeenotFound extends Exception {
    public EmployeenotFound(String message) {
        super(message);
    }
}

class ProductnotFound extends Exception {
    public ProductnotFound(String message) {
        super(message);
    }
}

public class hash {
    private static Map<Integer, String> E = new HashMap<>();
    private static Map<String, Double> P = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void addEmployee(int id, String name) {
        E.put(id, name);
    }

    public static String getEmployee(int id) throws EmployeenotFound {
        if (!E.containsKey(id)) {
            throw new EmployeenotFound("Error: Employee ID not found!");
        }
        return E.get(id);
    }

    public static void displayEmployees() {
        System.out.println("Employee Map: " + E);
    }

    public static void addProduct(String id, double price) {
        P.put(id, price);
    }

    public static void applyDiscount(String productId, double percentage)
            throws ProductnotFound, IllegalArgumentException {
        if (!P.containsKey(productId)) {
            throw new ProductnotFound("Error: Product ID not found!");
        }
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Error: Discount percentage must be between 0 and 100!");
        }
        double originalPrice = P.get(productId);
        double discountedPrice = originalPrice * (1 - percentage / 100);
        P.put(productId, discountedPrice);
        System.out.printf("New price for %s: $%.2f%n", productId, discountedPrice);
    }

    public static void displayProducts() {
        System.out.println("Product Map: " + P);
    }

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Get Employee by ID");
            System.out.println("4. Add Product");
            System.out.println("5. Display Products");
            System.out.println("6. Apply Discount to Product");
            System.out.println("7. Exit");
            System.out.print("Choose an option (1-7): ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Enter Employee ID: ");
                        int empId = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Employee Name: ");
                        String empName = sc.nextLine();
                        addEmployee(empId, empName);
                        System.out.println("Employee added.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format.");
                    }
                    break;

                case "2":
                    displayEmployees();
                    break;

                case "3":
                    try {
                        System.out.print("Enter Employee ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        String name = getEmployee(id);
                        System.out.println("Name for ID " + id + ": " + name);
                    } catch (EmployeenotFound e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format.");
                    }
                    break;

                case "4":
                        System.out.print("Enter Product ID: ");
                        String pid = sc.nextLine();
                        System.out.print("Enter Product Price: ");
                        double price = Double.parseDouble(sc.nextLine());
                        addProduct(pid, price);
                        System.out.println("Product added.");
                    
                    break;

                case "5":
                    displayProducts();
                    break;

                case "6":
                    try {
                        System.out.print("Enter Product ID: ");
                        String pid = sc.nextLine();
                        System.out.print("Enter Discount Percentage: ");
                        double discount = Double.parseDouble(sc.nextLine());
                        applyDiscount(pid, discount);
                    } catch (ProductnotFound | IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "7":
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-7.");
            }
        }
    }
}
