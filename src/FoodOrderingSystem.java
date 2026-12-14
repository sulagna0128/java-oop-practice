import java.util.ArrayList;
import java.util.List;

public class FoodOrderingSystem {
    record MenuItem(String name, long price) {
        MenuItem {
            if (price < 0) throw new IllegalArgumentException("Invalid price");
        }
    }
    interface DiscountPolicy { long discount(long subtotal); }

    static class RegularDiscount implements DiscountPolicy {
        @Override public long discount(long subtotal) { return 0; }
    }
    static class MemberDiscount implements DiscountPolicy {
        @Override public long discount(long subtotal) { return subtotal / 10; }
    }

    static class Order {
        private final List<MenuItem> items = new ArrayList<>();
        private final DiscountPolicy policy;
        Order(DiscountPolicy policy) { this.policy = policy; }
        void add(MenuItem item) { items.add(item); }
        long subtotal() {
            long total = 0;
            for (MenuItem item : items) total = Math.addExact(total, item.price());
            return total;
        }
        void printBill() {
            for (MenuItem item : items) System.out.println(item.name() + ": Rs. " + item.price());
            long subtotal = subtotal();
            long discount = policy.discount(subtotal);
            if (discount < 0 || discount > subtotal) throw new IllegalStateException("Invalid discount");
            System.out.println("Subtotal: Rs. " + subtotal);
            System.out.println("Discount: Rs. " + discount);
            System.out.println("Total: Rs. " + (subtotal - discount));
        }
    }

    public static void main(String[] args) {
        Order order = new Order(new MemberDiscount());
        order.add(new MenuItem("Pasta", 240));
        order.add(new MenuItem("Coffee", 120));
        order.printBill();
    }
}
