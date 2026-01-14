package week10;


/**
 * Write a description of class i here.
 *
 * @author (Subika)
 * @version (a version number or a date)
 */
public class PremiumOrder extends Order {

    public PremiumOrder(int id, String name, double amt) {
        super(id, name, amt);
    }

    @Override
    public double calculateFinalAmount() {
        return super.calculateFinalAmount() - (getAmount() * 0.10);
    }
}