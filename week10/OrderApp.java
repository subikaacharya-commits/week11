package week10;

public class OrderApp {
    public static void main(String[] args) {

        Order o1 = new NormalOrder(1, "Subika", 5000);
        Order o2 = new PremiumOrder(2, "Acharya", 8000);

        System.out.println("Normal Order Final: " + o1.calculateFinalAmount());
        System.out.println("Premium Order Final: " + o2.calculateFinalAmount());
        System.out.println("Premium with Discount: " + o2.calculateFinalAmount(500));
    }
}