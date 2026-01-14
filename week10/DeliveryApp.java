package week10;

public class DeliveryApp {
    public static void main(String[] args) {

        BikeDelivery bike = new BikeDelivery(101, "Sumi", 3000);
        CarDelivery car = new CarDelivery(102, "Subika", 4000);

        System.out.println("Bike Delivery Partner:");
        System.out.println(bike);
        System.out.println("Payment: " + bike.calculatePayment());
        System.out.println("Payment with extra orders: " + bike.calculatePayment(5));

        System.out.println("\nCar Delivery Partner:");
        System.out.println(car);
        System.out.println("Payment: " + car.calculatePayment());
        System.out.println("Payment with extra orders: " + car.calculatePayment(3));
    }
}