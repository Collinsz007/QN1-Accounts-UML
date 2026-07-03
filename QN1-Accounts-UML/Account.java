/**
 * Base type for every kind of account in the module. It carries the
 * fields and behaviour that all accounts share, and leaves withdraw()
 * abstract because each subtype withdraws money under different rules.
 */
public abstract class Account implements Statement {

    protected String accountNo;
    protected double balance;

    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    /**
     * Withdraws {@code amount} from the account. Each subclass enforces
     * its own rule about how far the balance is allowed to fall.
     *
     * @return true if the withdrawal was allowed and applied, false otherwise
     */
    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    public String getAccountNo() {
        return accountNo;
    }

    @Override
    public String generateStatement() {
        return "Account No: " + accountNo + ", Balance: UGX " + balance;
    }
}
