public class SavingsAccount extends Account {

    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    /**
     * A savings account may never go negative: any withdrawal that would
     * push the balance below zero is refused.
     */
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (balance - amount < 0) {
            return false;
        }
        balance -= amount;
        return true;
    }

    /** Adds rate% of the current balance to the balance. */
    public void addInterest() {
        balance += balance * (rate / 100.0);
    }
}
