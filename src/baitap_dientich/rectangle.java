package baitap_dientich;

public class rectangle {
    private Double width;
    private Double height;

    public rectangle(Double width, Double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width * height);
    }

    @Override
    public String toString() {
        return "Rectangle(width=" + width +
                ", height=" + height +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() + ")";
    }
}
