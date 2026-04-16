//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    // Circle
    System.out.println("---------Circle---------\n");
    Circle circle = new Circle();
    circle.setRadius(5);
    System.out.println(circle);
    System.out.println("Area of Circle: " + String.format("%.3f",circle.calculateArea()));
    System.out.println("Circle Circumference: " + String.format("%.3f",circle.calculateCircumference()));

    // Rectangle
    System.out.println("\n---------Rectangle---------\n");
    Rectangle rectangle = new Rectangle();
    rectangle.setHeight(4);
    rectangle.setWidth(6);
    System.out.println(rectangle);
    System.out.println("Area of Rectangle: " + rectangle.calculateArea());
    System.out.println("Rectangle Perimeter: " +rectangle.calculateCircumference());
    // Triangle
    System.out.println("\n---------Triangle---------\n");
    Triangle triangle = new Triangle();
    triangle.setHeight(8);
    triangle.setBase(10);
    System.out.println(triangle);
    System.out.println("Area of Triangle: " + triangle.calculateArea());
    System.out.println("Triangle Perimeter: " + triangle.calculateCircumference());


}

