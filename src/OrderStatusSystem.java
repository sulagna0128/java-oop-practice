public class OrderStatusSystem {
    enum Status { PLACED, SHIPPED, DELIVERED, CANCELLED }

    static class Order {
        private final int id;
        private Status status = Status.PLACED;
        Order(int id) { this.id = id; }

        boolean update(Status next) {
            if (next == null) return false;
            boolean allowed = switch (status) {
                case PLACED -> next == Status.SHIPPED || next == Status.CANCELLED;
                case SHIPPED -> next == Status.DELIVERED;
                case DELIVERED, CANCELLED -> false;
            };
            if (allowed) status = next;
            return allowed;
        }

        void display() { System.out.println("Order " + id + ": " + status); }
    }

    public static void main(String[] args) {
        Order order = new Order(101);
        order.display();
        System.out.println("Skip shipping: " + order.update(Status.DELIVERED));
        order.update(Status.SHIPPED);
        order.display();
        order.update(Status.DELIVERED);
        order.display();
        System.out.println("Cancel delivered order: " + order.update(Status.CANCELLED));
    }
}
