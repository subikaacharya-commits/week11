package week10;


/**
 * Write a description of class o here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class SavingsAccount extends Account {

    public SavingsAccount(int accountNo, String holderName, double balance) {
        super(accountNo, holderName, balance);
    }

    @Override
    public double calculateInterest() {
        double interest = super.calculateInterest();
        interest += balance * 0.05; // 5% interest
        return interest;
    }

    public double calculateInterest(double rate) {
        return balance * rate;
    }
}