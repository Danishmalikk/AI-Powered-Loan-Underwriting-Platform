import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class BankAccount {
    private static final AtomicReferenceFieldUpdater<BankAccount, Double> balanceUpdater =
            AtomicReferenceFieldUpdater.newUpdater(BankAccount.class, Double.TYPE, "balance");

    private volatile double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public boolean withdraw(double amount) {
        double currentBalance;
        double newBalance;

        do {
            currentBalance = balance;
            newBalance = currentBalance - amount;

            if (newBalance < 0) {
                return false;
            }
        } while (!balanceUpdater.compareAndSet(this, currentBalance, newBalance));

        return true;
    }
}