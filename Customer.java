package restaurantmanagementapp;

public class Customer extends Person implements Discount {

    private String customerId;
    private int loyaltyPoints;

    public Customer() {

    }

    public Customer(String name, String contactNumber, String email, String customerId, int loyaltyPoints) {
        super(name, contactNumber, email);
        this.customerId = customerId;
        this.loyaltyPoints = loyaltyPoints;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    @Override
    public double calculateDiscount(double amount) {
        return amount * loyaltyPoints / 1000;
    }

    @Override
    public String toString() {
        return super.toString() + ", Customer ID: " + customerId + ", Loyalty Points: " + loyaltyPoints;
    }

}//Customer
