public class Rectangle extends Shape{
    private double height;
    private double width;

    public Rectangle(int x, int y, double height, double width){
        super(x,y);
        this.height = height;
        this.width = width;
    }

    public Rectangle(double height, double width){
        this. height = height;
        this.width = width;
    }

    public double getHeight(){
        return height;
    }

    public void setHeight(double height){
        this.height = height;
    }

    public double getWidth(){
        return width;
    }

    public void setWidth(double width){
        this.width = width;
    }

    public double calculateArea(){
        return Math.round((width * height) * 100.0) / 100.0;
    }

    public double calculateCircumference(){
        return Math.round((2 * (width + height)) * 100.0) / 100.0;
    }
}
