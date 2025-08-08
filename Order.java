package restaurantmanagementapp;

import java.util.ArrayList;

public class Order {

    private String orderId;
    private ArrayList<MenuItem> orderedItems;

    public Order() {
        orderedItems = new ArrayList<>();
    }

    public Order(String orderId) {
        this.orderId = orderId;
        this.orderedItems = new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public ArrayList<MenuItem> getOrderedItems() {
        return orderedItems;
    }

    public void addOrderedItem(MenuItem item) {
        orderedItems.add(item);
    }

    public double calculateTotalAmount() {
        double total = 0;
        for (MenuItem item : orderedItems) {
            total += item.getPrice();
        }
        return total;
    }

    public void printReceipt() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Ordered Items:");
        for (MenuItem item : orderedItems) {
            System.out.println(item);
        }
        System.out.println("Total Amount: $" + calculateTotalAmount());
    }

    @Override
    public String toString() {
        String st = "Menu";
        for (MenuItem item : orderedItems) {
            st += item.toString() + "\n";
        }
        return st;
    }

}//Order
