import java.util.ArrayList;
import java.util.List;

/**
 * A Customer aggregates zero or more Accounts. Aggregation (not
 * composition) is used because an Account is meaningful and can be
 * managed independently of the Customer object that holds it.
 */
public class Customer {

    private String name;
    private List<Account> accounts;

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account a) {
        accounts.add(a);
    }

    /** Sum of the balances of every account this customer holds. */
    public double totalWorth() {
        double total = 0;
        for (Account a : accounts) {
            total += a.getBalance();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}
