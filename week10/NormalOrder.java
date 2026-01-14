package week10;



public class NormalOrder extends Order {

    public NormalOrder(int id, String name, double amt) {
        super(id, name, amt);
    }

    @Override
    public double calculateFinalAmount() {
        return super.calculateFinalAmount() + 50;
    }
}