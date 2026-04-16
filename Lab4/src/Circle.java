public class Circle extends Shape{
    private double radius ;

    public Circle(int x, int y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    public Circle() {
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    @Override
    public double calculateArea() {
        double area = Math.PI * radius * radius;
        return area;
    }

    @Override
    public double calculateCircumference() {
        double circumference = 2 * Math.PI * radius;
        return circumference;
    }
}
