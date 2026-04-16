public class Main {
    static void main() {

        Circle circle = new Circle(7.5);
        Circle circle1 = new Circle(1, 2, 10);

        Rectangle rectangle = new Rectangle(5, 4);
        Rectangle rectangle1 = new Rectangle(3, 4, 6, 7);

        Triangle triangle = new Triangle(8.66, 10);
        Triangle triangle1 = new Triangle(5, 6, 4.33, 5);

        System.out.println("\nCircle Tests: ");
        System.out.println("Radius: " + circle.getRadius());
        circle.setRadius(8.5);
        System.out.println("Radius after setting another value: " + circle.getRadius());
        System.out.println("Circle Area = " + circle.calculateArea());
        System.out.println("Circle Circumference = " + circle.calculateCircumference());
        System.out.println("-------------------------------------");
        System.out.println("x = " + circle1.getX());
        System.out.println("y = " + circle1.getY());
        System.out.println("Radius: " + circle1.getRadius());
        circle1.setRadius(5.5);
        System.out.println("Radius after setting another value: " + circle1.getRadius());
        System.out.println("Circle Area = " + circle1.calculateArea());
        System.out.println("Circle Circumference = " + circle1.calculateCircumference());
        System.out.println("End of Circle Tests.");

        System.out.println("\n-------------------------------------");
        System.out.println("\nRectangle Tests: ");
        System.out.println("height: " + rectangle.getHeight());
        System.out.println("width: " + rectangle.getWidth());
        rectangle.setHeight(8);
        rectangle.setWidth(10);
        System.out.println("Height after setting another value: " + rectangle.getHeight());
        System.out.println("Width after setting another value: " + rectangle.getWidth());
        System.out.println("Rectangle Area = " + rectangle.calculateArea());
        System.out.println("Rectangle Circumference = " + rectangle.calculateCircumference());
        System.out.println("-------------------------------------");
        System.out.println("height: " + rectangle1.getHeight());
        System.out.println("width: " + rectangle1.getWidth());
        System.out.println("x = " + rectangle1.getX());
        System.out.println("y = " + rectangle1.getY());
        rectangle1.setHeight(2);
        rectangle1.setWidth(3);
        System.out.println("Height after setting another value: " + rectangle1.getHeight());
        System.out.println("Width after setting another value: " + rectangle1.getWidth());
        System.out.println("Rectangle Area = " + rectangle1.calculateArea());
        System.out.println("Rectangle Circumference = " + rectangle1.calculateCircumference());
        System.out.println("End of Rectangle Tests.");

        System.out.println("\n-------------------------------------");
        System.out.println("\nTriangle Tests: ");
        System.out.println("height: " + triangle.getHeight());
        System.out.println("base: " + triangle.getBase());
        triangle.setHeight(6);
        triangle.setBase(8);
        System.out.println("Height after setting another value: " + triangle.getHeight());
        System.out.println("Base after setting another value: " + triangle.getBase());
        System.out.println("triangle Area = " + triangle.calculateArea());
        System.out.println("triangle Circumference = " + triangle.calculateCircumference());
        System.out.println("-------------------------------------");
        System.out.println("height: " + triangle1.getHeight());
        System.out.println("width: " + triangle1.getBase());
        System.out.println("x = " + triangle1.getX());
        System.out.println("y = " + triangle1.getY());
        triangle1.setHeight(8.66);
        triangle1.setBase(10);
        System.out.println("Height after setting another value: " + triangle1.getHeight());
        System.out.println("Width after setting another value: " + triangle1.getBase());
        System.out.println("Triangle Area = " + triangle1.calculateArea());
        System.out.println("Triangle Circumference = " + triangle1.calculateCircumference());
        System.out.println("End of Triangle Tests.");
        int [] i = new int[2];
        System.out.println(i.length);
    }
}
