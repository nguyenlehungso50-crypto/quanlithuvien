package BTTUAN10;

// Lớp trừu tượng: không thể tạo đối tượng trực tiếp
public abstract class Shape {
    private String color;

    // Constructor không tham số
    public Shape() {
        this.color = "Chưa có màu";
    }

    // Constructor đầy đủ tham số
    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Phương thức trừu tượng: lớp con bắt buộc phải viết nội dung
    public abstract double getArea();

    @Override
    public String toString() {
        return "color=" + color;
    }
}