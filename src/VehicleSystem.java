public class VehicleSystem {
    static class Vehicle {
        private final String registration;

        Vehicle(String registration) { this.registration = registration; }

        void start() { System.out.println(registration + " has started."); }
    }

    static class Car extends Vehicle {
        private final int seats;

        Car(String registration, int seats) {
            super(registration);
            this.seats = seats;
        }

        void showSeats() { System.out.println("Car seats: " + seats); }
    }

    public static void main(String[] args) {
        Car car = new Car("WB-DEMO-01", 5);
        car.start(); // Inherited from Vehicle.
        car.showSeats();
    }
}
