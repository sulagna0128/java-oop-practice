import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelReservation {
    record Booking(String guest, LocalDate checkIn, LocalDate checkOut) {
        Booking {
            if (guest == null || guest.isBlank() || checkIn == null || checkOut == null
                    || !checkOut.isAfter(checkIn))
                throw new IllegalArgumentException("Invalid reservation");
        }
    }

    static class Room {
        private final int number;
        private final List<Booking> bookings = new ArrayList<>();
        Room(int number) { this.number = number; }

        boolean reserve(Booking request) {
            for (Booking existing : bookings) {
                // Checkout is exclusive; same-day turnover is allowed.
                if (request.checkIn().isBefore(existing.checkOut())
                        && existing.checkIn().isBefore(request.checkOut())) return false;
            }
            bookings.add(request);
            return true;
        }
        void display() {
            for (Booking booking : bookings) {
                System.out.printf("Room %d | %s | %s to %s%n", number, booking.guest(),
                    booking.checkIn(), booking.checkOut());
            }
        }
    }

    public static void main(String[] args) {
        Room room = new Room(101);
        LocalDate start = LocalDate.of(2030, 1, 10);
        System.out.println("First booking: " + room.reserve(new Booking("Maya", start, start.plusDays(3))));
        System.out.println("Overlapping booking: " + room.reserve(new Booking("Raj", start.plusDays(1), start.plusDays(4))));
        System.out.println("Adjacent booking: " + room.reserve(new Booking("Raj", start.plusDays(3), start.plusDays(5))));
        room.display();
    }
}
