public class CircleAreaCalculator {
    double radius;

    public CircleAreaCalculator(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    public void displayDetails() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
        System.out.println("Circumference: " + calculateCircumference());
    }

    public static void main(String[] args) {
        CircleAreaCalculator circle = new CircleAreaCalculator(5.0);
        circle.displayDetails();
    }
}