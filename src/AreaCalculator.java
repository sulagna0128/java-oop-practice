public class AreaCalculator {
    static class Calculator {
        double area(double radius) {
            requirePositive(radius);
            return Math.PI * radius * radius;
        }

        double area(double length, double width) {
            requirePositive(length);
            requirePositive(width);
            return length * width;
        }

        double area(double a, double b, double c) {
            requirePositive(a); requirePositive(b); requirePositive(c);
            if (a + b <= c || a + c <= b || b + c <= a)
                throw new IllegalArgumentException("Invalid triangle");
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        private void requirePositive(double value) {
            if (!Double.isFinite(value) || value <= 0)
                throw new IllegalArgumentException("Dimension must be positive and finite");
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.printf("Circle: %.2f%n", calc.area(5));
        System.out.printf("Rectangle: %.2f%n", calc.area(4, 6));
        System.out.printf("Triangle: %.2f%n", calc.area(3, 4, 5));
    }
}
