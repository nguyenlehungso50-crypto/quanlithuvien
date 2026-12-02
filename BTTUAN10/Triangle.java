package BTTUAN10;

public class Triangle extends Shape {
    private int base;
    private int height;

    // Constructor không tham số
    public Triangle() {
        super();
    }

    // Constructor đầy đủ tham số
    public Triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        if (base > 0) {
            this.base = base;
        }
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (height > 0) {
            this.height = height;
        }
    }

    // Diện tích hình tam giác = 1/2 * đáy * cao
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle[base=" + base + ", height=" + height
                + ", " + super.toString() + ", area=" + getArea() + "]";
    }
}