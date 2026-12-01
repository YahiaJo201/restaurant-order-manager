import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        restaurant.addMenuItem(new MenuItem(1, "Burger", 150, "Main Course"));
        restaurant.addMenuItem(new MenuItem(2, "Pizza", 200, "Main Course"));
        restaurant.addMenuItem(new MenuItem(3, "Pasta", 180, "Main Course"));
        restaurant.addMenuItem(new MenuItem(4, "Cola", 40, "Drinks"));

        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> {
                    int id = readInt("Item ID: ");
                    String name = readString("Item name: ");
                    double price = readDouble("Item price: ");
                    String category = readString("Item category: ");
                    if (price < 0) {
                        System.out.println("Price cannot be negative.");
                    } else if (restaurant.addMenuItem(new MenuItem(id, name, price, category))) {
                        System.out.println("Menu item added successfully.");
                    }
                }
                case 2 -> {
                    int id = readInt("Item ID to remove: ");
                    if (restaurant.removeMenuItem(id)) {
                        System.out.println("Menu item removed successfully.");
                    }
                }
                case 3 -> restaurant.displayMenu();
                case 4 -> {
                    int id = readInt("Item ID to search: ");
                    restaurant.searchMenuItem(id);
                }
                case 5 -> {
                    int orderId = readInt("Order ID: ");
                    String customer = readString("Customer name: ");
                    if (restaurant.createOrder(orderId, customer)) {
                        System.out.println("Order created successfully (PENDING).");
                    }
                }
                case 6 -> {
                    int orderId = readInt("Order ID: ");
                    int itemId = readInt("Menu item ID: ");
                    int quantity = readInt("Quantity: ");
                    if (restaurant.addItemToOrder(orderId, itemId, quantity)) {
                        System.out.println("Item added to order successfully.");
                    }
                }
                case 7 -> {
                    int orderId = readInt("Order ID: ");
                    int itemId = readInt("Menu item ID to remove: ");
                    if (restaurant.removeItemFromOrder(orderId, itemId)) {
                        System.out.println("Item removed from order successfully.");
                    } else {
                        System.out.println("Nothing was removed.");
                    }
                }
                case 8 -> {
                    int orderId = readInt("Order ID: ");
                    restaurant.displayOrder(orderId);
                }
                case 9 -> {
                    int orderId = readInt("Order ID: ");
                    if (restaurant.addOrderToKitchenQueue(orderId)) {
                        System.out.println("Order added to the kitchen queue (IN_KITCHEN).");
                    }
                }
                case 10 -> {
                    if (restaurant.processNextOrder()) {
                        System.out.println("Next order processed successfully (COMPLETED).");
                    }
                }
                case 11 -> {
                    int orderId = readInt("Order ID: ");
                    restaurant.searchOrder(orderId);
                }
                case 12 -> {
                    int orderId = readInt("Order ID: ");
                    restaurant.checkOrderStatus(orderId);
                }
                case 13 -> restaurant.displayCompletedOrders();
                case 14 -> {
                    int orderId = readInt("Order ID to cancel: ");
                    if (restaurant.cancelOrder(orderId)) {
                        System.out.println("Order cancelled successfully.");
                    }
                }
                case 15 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice. Please enter a number from 1 to 15.");
            }
        } while (choice != 15);
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Restaurant Order Manager =====");
        System.out.println("1.  Add Menu Item");
        System.out.println("2.  Remove Menu Item");
        System.out.println("3.  Display Menu");
        System.out.println("4.  Search Menu Item");
        System.out.println("5.  Create Order");
        System.out.println("6.  Add Item to Order");
        System.out.println("7.  Remove Item from Order");
        System.out.println("8.  Display Order");
        System.out.println("9.  Add Order to Kitchen Queue");
        System.out.println("10. Process Next Order");
        System.out.println("11. Search Order");
        System.out.println("12. Check Order Status");
        System.out.println("13. Display Completed Orders");
        System.out.println("14. Cancel Order");
        System.out.println("15. Exit");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }
}