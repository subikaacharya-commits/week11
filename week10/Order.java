package week10;



public class Order {
    private int orderId;
    private String customerName;
    private double amount;

    public Order(int orderId, String customerName, double amount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public double calculateFinalAmount() {
        return amount;
    }

    public double calculateFinalAmount(double discountAmount) {
        return amount - discountAmount;
    }

    @Override
    public String toString() {
        return orderId + " | " + customerName + " | " + amount;
    }
}