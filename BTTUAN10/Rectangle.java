package BTTUAN10;

public class Rectangle extends Shape {
    private int length;
    private int width;

    // Constructor không tham số
    public Rectangle() {
        super();
    }

    // Constructor đầy đủ tham số
    public Rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        if (length > 0) {
            this.length = length;
        }
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        if (width > 0) {
            this.width = width;
        }
    }

    // Diện tích hình chữ nhật = dài * rộng
    @Override
    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle[length=" + length + ", width=" + width
                + ", " + super.toString() + ", area=" + getArea() + "]";
    }
}