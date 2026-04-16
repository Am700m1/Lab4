public class Triangle extends Shape {
    private double height;
    private double base;

    public Triangle(int x, int y, double height, double base) {
        super(x, y);
        this.height = height;
        this.base = base;
    }

    public Triangle(double height, double base) {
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
    public double calculateArea() {
        return Math.round((1.0/2 * base * height) * 100.0)/100.0;
    }

    @Override
    public double calculateCircumference() {
        return Math.round((3 * base) * 100.0) / 100.0;
    }
}
