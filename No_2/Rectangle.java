public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return (length * width);
    }

    public String toString() {
        String result = super.toString() + " with the length of " + length + " and with the width of " + width;
        return result;
    }
}
