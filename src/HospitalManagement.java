import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HospitalManagement {
    record Doctor(int id, String name, String specialty) {}
    record Patient(int id, String name) {}
    record Appointment(Doctor doctor, Patient patient, LocalDateTime time) {}

    static class Hospital {
        private final List<Appointment> appointments = new ArrayList<>();

        boolean schedule(Doctor doctor, Patient patient, LocalDateTime time) {
            if (doctor == null || patient == null || time == null)
                throw new IllegalArgumentException("Missing appointment details");
            if (time.getMinute() % 30 != 0 || time.getSecond() != 0 || time.getNano() != 0)
                throw new IllegalArgumentException("Use 30-minute appointment slots");
            for (Appointment appointment : appointments) {
                if (appointment.time().equals(time)
                        && (appointment.doctor().id() == doctor.id()
                        || appointment.patient().id() == patient.id())) return false;
            }
            appointments.add(new Appointment(doctor, patient, time));
            return true;
        }

        void display() {
            for (Appointment appointment : appointments) {
                System.out.printf("%s | %s (%s) | %s%n", appointment.time(),
                    appointment.doctor().name(), appointment.doctor().specialty(),
                    appointment.patient().name());
            }
        }
    }

    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        Doctor doctor = new Doctor(1, "Dr. Roy", "Cardiology");
        Patient first = new Patient(1, "Rina");
        Patient second = new Patient(2, "Dev");
        LocalDateTime slot = LocalDateTime.of(2030, 1, 10, 10, 0);
        System.out.println("First appointment: " + hospital.schedule(doctor, first, slot));
        System.out.println("Conflicting appointment: " + hospital.schedule(doctor, second, slot));
        System.out.println("Next slot: " + hospital.schedule(doctor, second, slot.plusMinutes(30)));
        hospital.display();
    }
}
