public class BankingTransactions {
    static class InsufficientFundsException extends Exception {
        private static final long serialVersionUID = 1L;
        InsufficientFundsException(String message) { super(message); }
    }

    static class Account {
        private final String name;
        private long balance;
        Account(String name, long balance) {
            if (balance < 0) throw new IllegalArgumentException("Negative balance");
            this.name = name;
            this.balance = balance;
        }

        void transferTo(Account recipient, long amount) throws InsufficientFundsException {
            if (recipient == null || recipient == this || amount <= 0)
                throw new IllegalArgumentException("Invalid transfer");
            if (balance < amount) throw new InsufficientFundsException("Insufficient funds in " + name);
            long newRecipientBalance = Math.addExact(recipient.balance, amount);
            // Validate first, then update both accounts.
            balance -= amount;
            recipient.balance = newRecipientBalance;
        }

        void display() { System.out.println(name + ": Rs. " + balance); }
    }

    public static void main(String[] args) {
        Account sender = new Account("Asha", 5000);
        Account receiver = new Account("Vikram", 1000);
        try {
            sender.transferTo(receiver, 2000);
            sender.transferTo(receiver, 4000);
        } catch (InsufficientFundsException e) {
            System.out.println("Transfer rejected: " + e.getMessage());
        }
        sender.display();
        receiver.display();
    }
}
