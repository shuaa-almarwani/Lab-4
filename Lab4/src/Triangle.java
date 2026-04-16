public class Triangle extends Shape {

    private double height ;
    private double base;

    public Triangle() {
    }

    public Triangle(int x, int y, double height, double base) {
        super(x, y);
        this.height = height;
        this.base = base;
    }



    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "height=" + height +
                ", base=" + base +
                '}';
    }

    @Override
    public double calculateArea() {
        double area = 0.5 * base * height;
        return area;
    }

    @Override
    public double calculateCircumference() {
       double circumference = base * 3 ;
        return circumference;
    }
}
