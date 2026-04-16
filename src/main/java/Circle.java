public class Circle extends Shape {
    private double radius;

    public Circle(int x, int y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    public Circle(double radius){
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.round((Math.PI * radius *radius) * 100.0) / 100.0;
    }

    @Override
    public double calculateCircumference() {
        return Math.round((2 * radius * Math.PI) * 100.0) / 100.0;
    }
}
