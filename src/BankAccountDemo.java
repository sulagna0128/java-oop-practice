public class BankAccountDemo {
    static class BankAccount {
        private final String accountHolder;
        private long balance; // Whole rupees for this demonstration.

        BankAccount(String accountHolder, long balance) {
            if (balance < 0) throw new IllegalArgumentException("Negative opening balance");
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        void deposit(long amount) {
            if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
            balance = Math.addExact(balance, amount);
        }

        boolean withdraw(long amount) {
            if (amount <= 0 || amount > balance) return false;
            balance -= amount;
            return true;
        }

        long getBalance() { return balance; }
        String getAccountHolder() { return accountHolder; }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Priya", 5000);
        account.deposit(1500);
        System.out.println("Withdrawal successful: " + account.withdraw(2000));
        System.out.println("Excess withdrawal successful: " + account.withdraw(6000));
        System.out.println(account.getAccountHolder() + " balance: Rs. " + account.getBalance());
    }
}
