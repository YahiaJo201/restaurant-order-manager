import java.util.*;

public class Restaurant {
    private final ArrayList<MenuItem> menu;
    private final LinkedList<Order> kitchenQueue;
    private final HashMap<Integer, Order> orders;
    private final LinkedHashMap<Integer, Order> completedOrders;

    public Restaurant() {
        this.menu = new ArrayList<>();
        this.kitchenQueue = new LinkedList<>();
        this.orders = new HashMap<>();
        this.completedOrders = new LinkedHashMap<>();
    }

    private MenuItem findMenuItem(int id) {
        for (MenuItem item : menu) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean addMenuItem(MenuItem item) {
        if (findMenuItem(item.getId()) != null) {
            System.out.println("A menu item with ID " + item.getId() + " already exists.");
            return false;
        }
        menu.add(item);
        return true;
    }

    public boolean removeMenuItem(int id) {
        boolean removed = menu.removeIf(item -> item.getId() == id);
        if (!removed) {
            System.out.println("No menu item found with ID " + id);
        }
        return removed;
    }

    public void displayMenu() {
        if (menu.isEmpty()) {
            System.out.println("The menu is empty.");
            return;
        }
        for (MenuItem item : menu) {
            System.out.println(item);
        }
    }
    public boolean displayOrder(int id) {
        MenuItem item = findMenuItem(id);
        if (item == null) {
            System.out.println("No menu item found with ID " + id);
            return false;
        }
        System.out.println(item);
        return true;
    }

}
