import java.util.ArrayList;
import java.util.List;

public class UniversitySystem {
    static class Professor {
        private final String name;
        Professor(String name) { this.name = name; }
        String getName() { return name; }
    }

    static class Department {
        private final String name;
        private final List<Professor> professors = new ArrayList<>();
        Department(String name) { this.name = name; }
        void addProfessor(Professor professor) { professors.add(professor); }
        void removeProfessor(Professor professor) { professors.remove(professor); }
        void display() {
            System.out.println(name + " department:");
            for (Professor professor : professors) System.out.println(professor.getName());
        }
    }

    public static void main(String[] args) {
        // Professors are created independently of their departments.
        Professor professor = new Professor("Dr. Sen");
        Department computerScience = new Department("Computer Science");
        Department mathematics = new Department("Mathematics");
        computerScience.addProfessor(professor);
        computerScience.display();
        computerScience.removeProfessor(professor);
        mathematics.addProfessor(professor);
        mathematics.display();
    }
}
