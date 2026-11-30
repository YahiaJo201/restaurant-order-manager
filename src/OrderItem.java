public class OrderItem {
    private final MenuItem item;
    private final int quantity;

    public OrderItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public MenuItem getItem() {
        return item;
    }

    public double calculateSubtotal() {
        return item.getPrice() * quantity;
    }
}
