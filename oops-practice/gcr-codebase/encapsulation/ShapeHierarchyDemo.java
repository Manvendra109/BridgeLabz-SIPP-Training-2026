public class ShapeHierarchyDemo {
    abstract static class Shape {
        public abstract double area();

        public abstract double perimeter();
    }

    static class Circle extends Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        public double getRadius() {
            return radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;
        }
    }

    static class Rectangle extends Shape {
        private final double length;
        private final double width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        public double area() {
            return length * width;
        }

        @Override
        public double perimeter() {
            return 2 * (length + width);
        }
    }

    static class Triangle extends Shape {
        private final double sideA;
        private final double sideB;
        private final double sideC;

        Triangle(double sideA, double sideB, double sideC) {
            this.sideA = sideA;
            this.sideB = sideB;
            this.sideC = sideC;
        }

        @Override
        public double area() {
            double semiPerimeter = perimeter() / 2.0;
            return Math.sqrt(semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC));
        }

        @Override
        public double perimeter() {
            return sideA + sideB + sideC;
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5.0),
                new Rectangle(8.0, 4.0),
                new Triangle(3.0, 4.0, 5.0)
        };

        System.out.println("Shape Area Report");
        System.out.println("------------------");

        for (Shape shape : shapes) {
            System.out.printf("%-10s Area: %8.2f | Perimeter: %8.2f%n",
                    shape.getClass().getSimpleName(),
                    shape.area(),
                    shape.perimeter());
        }

        Circle circle = (Circle) shapes[0];
        System.out.println("Circle radius (getter only): " + circle.getRadius());
    }
}