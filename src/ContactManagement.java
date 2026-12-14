import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class ContactManagement {
    static class Contact {
        private final String name;
        private final String phone;
        Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }
        @Override public String toString() { return name + ": " + phone; }
    }

    static class PhoneBook {
        private final Map<String, Contact> contacts = new HashMap<>();
        private String key(String name) { return name.trim().toLowerCase(Locale.ROOT); }
        void save(Contact contact) { contacts.put(key(contact.name), contact); }
        Contact find(String name) { return contacts.get(key(name)); }
        boolean remove(String name) { return contacts.remove(key(name)) != null; }
        int size() { return contacts.size(); }
    }

    public static void main(String[] args) {
        PhoneBook book = new PhoneBook();
        book.save(new Contact("Riya", "DEMO-001"));
        book.save(new Contact("Aman", "DEMO-002"));
        System.out.println(book.find("riya"));
        book.save(new Contact("Riya", "DEMO-003"));
        System.out.println("Updated: " + book.find("RIYA"));
        System.out.println("Removed: " + book.remove("Aman"));
        System.out.println("Contact count: " + book.size());
    }
}
