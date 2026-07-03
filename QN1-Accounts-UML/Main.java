public class Main {
    public static void main(String[] args) {
        Customer joan = new Customer("Joan Nakato");

        SavingsAccount savings = new SavingsAccount("SAV-001", 500_000, 5);
        CurrentAccount current = new CurrentAccount("CUR-001", 100_000, 200_000);

        joan.addAccount(savings);
        joan.addAccount(current);

        savings.deposit(150_000);
        savings.addInterest();
        System.out.println(savings.generateStatement());

        boolean savingsResult = savings.withdraw(2_000_000); // should fail, insufficient funds
        System.out.println("Savings overdraw attempt allowed? " + savingsResult);

        current.withdraw(250_000); // goes negative, within overdraft
        System.out.println(current.generateStatement());

        boolean currentResult = current.withdraw(500_000); // should fail, exceeds overdraft
        System.out.println("Current overdraft-exceeding attempt allowed? " + currentResult);

        System.out.println(joan.getName() + "'s total worth: UGX " + joan.totalWorth());
    }
}
