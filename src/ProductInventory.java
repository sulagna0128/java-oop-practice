public class ProductInventory {
    static class Product {
        private final String name;
        private final int price;
        private final int quantity;

        Product(String name, int price) {
            this(name, price, 0);
        }

        Product(String name, int price, int quantity) {
            if (price < 0 || quantity < 0) throw new IllegalArgumentException("Invalid product");
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        void display() {
            System.out.printf("%s: %d units, stock value Rs. %d%n", name, quantity, (long) price * quantity);
        }
    }

    public static void main(String[] args) {
        new Product("Notebook", 50).display();
        new Product("Pen", 10, 30).display();
    }
}
