public class ShapeSystem {
    static class Shape {
        private final String color;
        Shape(String color) { this.color = color; }
        String getColor() { return color; }
    }

    static class Circle extends Shape {
        private final double radius;
        Circle(String color, double radius) {
            super(color);
            this.radius = radius;
        }
        double area() { return Math.PI * radius * radius; }
    }

    static class Rectangle extends Shape {
        private final double length, width;
        Rectangle(String color, double length, double width) {
            super(color);
            this.length = length;
            this.width = width;
        }
        double area() { return length * width; }
    }

    public static void main(String[] args) {
        Circle circle = new Circle("Blue", 4);
        Rectangle rectangle = new Rectangle("Green", 5, 3);
        System.out.printf("%s circle area: %.2f%n", circle.getColor(), circle.area());
        System.out.printf("%s rectangle area: %.2f%n", rectangle.getColor(), rectangle.area());
    }
}
