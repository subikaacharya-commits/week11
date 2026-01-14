package week10;


/**
 * Write a description of class g here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class CurrentAccount extends Account {

    public CurrentAccount(int accountNo, String holderName, double balance) {
        super(accountNo, holderName, balance);
    }

    @Override
    public double calculateInterest() {
        double interest = super.calculateInterest();
        interest += balance * 0.02; // 2% interest
        return interest;
    }

    public double calculateInterest(double rate) {
        return balance * rate;
    }
}
