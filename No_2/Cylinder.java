public class Cylinder extends Shape {
    private double height;
    private double width;

    public Cylinder(double width, double height) {
        super("Cylinder");
        this.height = height;
        this.width = width;
    }

    @Override
    public double area() {
        return (Math.PI * width * width * height);
    }

    public String toString() {
        String result = super.toString() + " with the width of " + width + " and with the height of " + height;
        return result;
    }
}
