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
    public void displayOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("No order found with ID " + orderId);
            return;
        }
        order.displayOrder();
    }

    private Order findOrder(int orderId){
        if(orders.containsKey(orderId)){
            return orders.get(orderId);
        }
        return null;
    }

    public boolean createOrder(int orderId , String customerName){
        if(findOrder(orderId) != null){
            System.out.println("An order with ID " + orderId + " already exists.");
            return false;
        }
        Order order = new Order(orderId, customerName);
        orders.put(orderId, order);
        return true;
    }

     public boolean addItemToOrder(int orderId , int menuItemId ,int quantity){
        Order order = findOrder(orderId);
        if(order == null){
            System.out.println("No order found with ID " + orderId);
            return false;
        }
        MenuItem item = findMenuItem(menuItemId);
        if (item == null) {
            System.out.println("No menu item found with ID " + menuItemId);
            return false;
        }
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return false;
        }
        return order.addItem(new OrderItem(item, quantity));

     }

    public boolean removeItemFromOrder(int orderId, int menuItemId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("No order found with ID " + orderId);
            return false;
        }
        return order.removeItem(menuItemId);
    }

    public boolean searchMenuItem(int id) {
        MenuItem item = findMenuItem(id);
        if (item == null) {
            System.out.println("No menu item found with ID " + id);
            return false;
        }
        System.out.println(item);
        return true;
    }

    public boolean addOrderToKitchenQueue(int orderId){
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("No order found with ID " + orderId);
            return false;
        }
        if(order.getStatus() != OrderStatus.PENDING){
            System.out.println("Only PENDING orders can be added to the kitchen queue. "
                    + "Current status: " + order.getStatus());
            return false;
        }
        kitchenQueue.add(order);
        order.updateStatus(OrderStatus.IN_KITCHEN);
        return true;
    }


    public boolean processNextOrder(){
        if(kitchenQueue.isEmpty()){
            System.out.println("No kitchen orders found.");
            return false;
        }
        Order order = kitchenQueue.peek();
        if(order.getItems().isEmpty()){
            System.out.println("This order has no items and cannot be processed.");
            return false;
        }
        kitchenQueue.poll();
        order.updateStatus(OrderStatus.COMPLETED);
        completedOrders.put(order.getOrderId(), order);
        return true;
    }

    public void searchOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("No order found with ID " + orderId);
            return;
        }
        order.displayOrder();
    }

    public void checkOrderStatus(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("No order found with ID " + orderId);
            return;
        }
        System.out.println("Order " + orderId + " status: " + order.getStatus());
    }

    public void displayCompletedOrders() {
        if (completedOrders.isEmpty()) {
            System.out.println("No completed orders yet.");
            return;
        }
        for (Order order : completedOrders.values()) {
            order.displayOrder();
            System.out.println("-------------------");
        }
    }
    public boolean cancelOrder(int orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("No order found with ID " + orderId);
            return false;
        }
        if (order.getStatus() == OrderStatus.COMPLETED) {
            System.out.println("A completed order cannot be cancelled.");
            return false;
        }
        if (order.getStatus() == OrderStatus.CANCELLED) {
            System.out.println("This order is already cancelled.");
            return false;
        }
        if (order.getStatus() == OrderStatus.IN_KITCHEN) {
            kitchenQueue.remove(order);
        }
        order.updateStatus(OrderStatus.CANCELLED);
        return true;
    }
}
