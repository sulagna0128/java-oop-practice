public class EmployeeIdGenerator {
    static class Employee {
        private static final String PREFIX = "EMP-";
        private static int nextId = 1001;
        private final String id;
        private final String name;

        Employee(String name) {
            this.name = name;
            this.id = PREFIX + nextId++;
        }

        static int totalCreated() { return nextId - 1001; }
        void display() { System.out.println(id + " | " + name); }
    }

    public static void main(String[] args) {
        new Employee("Aditi").display();
        new Employee("Rohan").display();
        new Employee("Neha").display();
        System.out.println("Employees created: " + Employee.totalCreated());
    }
}
