import java.util.ArrayList;

public class Order {
    private final int orderId;
    private final String customerName;
    private final ArrayList<OrderItem> items;
    private double total;
    private OrderStatus status;

    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.total = 0;
        this.status = OrderStatus.PENDING;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    private void calculateTotal() {
        total = 0;
        for (OrderItem item : items) {
            total += item.calculateSubtotal();
        }

    }
    public boolean addItem(OrderItem item) {
        if (status == OrderStatus.COMPLETED) {
            System.out.println("Order has been completed");
            return false;
        }
        if (status == OrderStatus.CANCELLED) {
            System.out.println("Order has been cancelled");
            return false;
        }
        items.add(item);
        calculateTotal();
        return true;
    }

    public boolean removeItem(int menuItemId) {
        if (status == OrderStatus.COMPLETED) {
            System.out.println("Order has been completed");
            return false;
        }
        if (status == OrderStatus.CANCELLED) {
            System.out.println("Order has been cancelled");
            return false;
        }
        boolean removed = items.removeIf(item -> item.getItem().getId() == menuItemId);
        calculateTotal();
        return removed;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + this.orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Status: " + status);
        if (items.isEmpty()) {
            System.out.println("No items in this order.");
        }
        for (OrderItem item : items) {
            System.out.println(item.getItem().getName() + " x " + item.getQuantity()
                    + " = " + item.calculateSubtotal());
        }
        System.out.println("Total Price: " + total);
    }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }
}