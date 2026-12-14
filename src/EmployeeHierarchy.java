public class EmployeeHierarchy {
    static class Person {
        private final String name;
        Person(String name) { this.name = name; }
        String getName() { return name; }
    }

    static class Employee extends Person {
        private final int id;
        Employee(String name, int id) {
            super(name);
            this.id = id;
        }
        int getId() { return id; }
    }

    static class Manager extends Employee {
        private final int teamSize;
        Manager(String name, int id, int teamSize) {
            super(name, id);
            this.teamSize = teamSize;
        }
        void display() {
            System.out.printf("Manager %s (#%d) leads %d employees.%n", getName(), getId(), teamSize);
        }
    }

    public static void main(String[] args) {
        new Manager("Meera", 201, 8).display();
    }
}
