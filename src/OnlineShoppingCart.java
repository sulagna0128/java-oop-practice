import java.util.ArrayList;
import java.util.List;

public class OnlineShoppingCart {
    static class Product {
        private final String name;
        private final int price;
        Product(String name, int price) {
            if (price < 0) throw new IllegalArgumentException("Invalid price");
            this.name = name;
            this.price = price;
        }
    }

    static class Cart {
        private final List<Product> items = new ArrayList<>();
        void add(Product product) { items.add(product); }
        boolean remove(Product product) { return items.remove(product); }
        long total() {
            long sum = 0;
            for (Product item : items) sum += item.price;
            return sum;
        }
        void display() {
            for (Product item : items) System.out.println(item.name + ": Rs. " + item.price);
            System.out.println("Total: Rs. " + total());
        }
    }

    public static void main(String[] args) {
        Cart cart = new Cart();
        Product book = new Product("Java Book", 499);
        Product mouse = new Product("Mouse", 799);
        cart.add(book);
        cart.add(mouse);
        cart.add(book);
        cart.display();
        cart.remove(book); // Removes one occurrence.
        System.out.println("After removing one book: Rs. " + cart.total());
    }
}
