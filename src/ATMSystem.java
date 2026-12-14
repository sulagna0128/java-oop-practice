public class ATMSystem {
    static abstract class ATM {
        private long balance;
        ATM(long balance) {
            if (balance < 0) throw new IllegalArgumentException("Invalid balance");
            this.balance = balance;
        }
        abstract long withdrawalLimit();

        final boolean withdraw(long amount) {
            if (amount <= 0 || amount > withdrawalLimit() || amount > balance) return false;
            balance -= amount;
            return true;
        }
        final long getBalance() { return balance; }
    }

    static class StandardATM extends ATM {
        StandardATM(long balance) { super(balance); }
        @Override long withdrawalLimit() { return 10000; }
    }

    static class PremiumATM extends ATM {
        PremiumATM(long balance) { super(balance); }
        @Override long withdrawalLimit() { return 25000; }
    }

    public static void main(String[] args) {
        ATM standard = new StandardATM(30000);
        ATM premium = new PremiumATM(30000);
        System.out.println("Standard withdrawal: " + standard.withdraw(15000));
        System.out.println("Premium withdrawal: " + premium.withdraw(15000));
        System.out.println("Premium balance: Rs. " + premium.getBalance());
    }
}
