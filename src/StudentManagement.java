public class StudentManagement {
    static class Student {
        String name;
        int rollNumber;
        int marks;

        Student(String name, int rollNumber, int marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks;
        }

        String result() {
            return marks >= 40 ? "Pass" : "Fail";
        }

        void display() {
            System.out.printf("%d | %s | %d | %s%n", rollNumber, name, marks, result());
        }
    }

    public static void main(String[] args) {
        Student first = new Student("Ananya", 101, 87);
        Student second = new Student("Rahul", 102, 35);
        first.display();
        second.display();
    }
}
