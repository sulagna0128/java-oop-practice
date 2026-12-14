public class PaymentGateway {
    interface PaymentMethod {
        boolean pay(long amount);
    }

    static class UpiPayment implements PaymentMethod {
        @Override public boolean pay(long amount) {
            if (amount <= 0) return false;
            System.out.println("Simulated UPI payment: Rs. " + amount);
            return true;
        }
    }

    static class CardPayment implements PaymentMethod {
        @Override public boolean pay(long amount) {
            if (amount <= 0) return false;
            System.out.println("Simulated card payment: Rs. " + amount);
            return true;
        }
    }

    static class Checkout {
        boolean complete(PaymentMethod method, long amount) {
            return method.pay(amount);
        }
    }

    public static void main(String[] args) {
        Checkout checkout = new Checkout();
        System.out.println("Success: " + checkout.complete(new UpiPayment(), 750));
        System.out.println("Success: " + checkout.complete(new CardPayment(), 1200));
        System.out.println("Invalid payment accepted: " + checkout.complete(new CardPayment(), -50));
    }
}
