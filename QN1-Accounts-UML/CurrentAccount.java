public class CurrentAccount extends Account {

    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    /**
     * A current account may go negative, but only as far as the
     * overdraft limit allows.
     */
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (balance - amount < -overdraft) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
