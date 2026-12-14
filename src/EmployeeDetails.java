public class EmployeeDetails {
    static class Employee {
        private final int id;
        private final String name;
        private final String department;

        Employee(int id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        void display() {
            System.out.printf("Employee %d: %s (%s)%n", this.id, this.name, this.department);
        }
    }

    public static void main(String[] args) {
        Employee developer = new Employee(1, "Ishita", "Engineering");
        Employee analyst = new Employee(2, "Arjun", "Finance");
        developer.display();
        analyst.display();
    }
}
