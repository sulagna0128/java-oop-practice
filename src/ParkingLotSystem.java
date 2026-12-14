import java.util.LinkedHashMap;
import java.util.Map;

public class ParkingLotSystem {
    enum VehicleType { CAR, BIKE }

    static abstract class Vehicle {
        private final String plate;
        Vehicle(String plate) { this.plate = plate; }
        abstract VehicleType type();
        abstract long hourlyRate();
    }
    static class Car extends Vehicle {
        Car(String plate) { super(plate); }
        @Override VehicleType type() { return VehicleType.CAR; }
        @Override long hourlyRate() { return 40; }
    }
    static class Bike extends Vehicle {
        Bike(String plate) { super(plate); }
        @Override VehicleType type() { return VehicleType.BIKE; }
        @Override long hourlyRate() { return 20; }
    }

    static class Slot {
        private final int number;
        private final VehicleType type;
        private Vehicle vehicle;
        Slot(int number, VehicleType type) { this.number = number; this.type = type; }
    }

    static class ParkingLot {
        private final Map<Integer, Slot> slots = new LinkedHashMap<>();
        boolean addSlot(int number, VehicleType type) {
            return slots.putIfAbsent(number, new Slot(number, type)) == null;
        }
        int park(Vehicle vehicle) {
            for (Slot slot : slots.values()) {
                if (slot.vehicle != null && slot.vehicle.plate.equals(vehicle.plate)) return -1;
            }
            for (Slot slot : slots.values()) {
                if (slot.vehicle == null && slot.type == vehicle.type()) {
                    slot.vehicle = vehicle;
                    return slot.number;
                }
            }
            return -1;
        }
        long exit(int number, int hours) {
            Slot slot = slots.get(number);
            if (slot == null || slot.vehicle == null || hours <= 0)
                throw new IllegalArgumentException("Invalid exit request");
            long fee = Math.multiplyExact(slot.vehicle.hourlyRate(), hours);
            slot.vehicle = null;
            return fee;
        }
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        lot.addSlot(1, VehicleType.CAR);
        lot.addSlot(2, VehicleType.BIKE);
        Car car = new Car("DEMO-C1");
        int carSlot = lot.park(car);
        System.out.println("Car slot: " + carSlot);
        System.out.println("Duplicate parking: " + lot.park(car));
        System.out.println("Bike slot: " + lot.park(new Bike("DEMO-B1")));
        System.out.println("Second car (full): " + lot.park(new Car("DEMO-C2")));
        System.out.println("Car fee: Rs. " + lot.exit(carSlot, 3));
        System.out.println("Second car (after exit): " + lot.park(new Car("DEMO-C2")));
    }
}
