package BTTUAN10;

public class Test {
    public static void main(String[] args) {
        // Shape s = new Shape("Đỏ");  // LỖI: không thể tạo đối tượng từ lớp trừu tượng

        Shape s1 = new Rectangle("Đỏ", 5, 3);
        Shape s2 = new Triangle("Xanh", 4, 6);

        System.out.println(s1);
        System.out.println(s2);

        // Dùng setter để thay đổi giá trị
        Rectangle r = new Rectangle();
        r.setColor("Vàng");
        r.setLength(10);
        r.setWidth(4);
        System.out.println(r);
        System.out.println("Diện tích: " + r.getArea());

        // Đa hình: mảng chứa nhiều loại hình
        Shape[] dsHinh = { s1, s2, r };
        double tong = 0;
        for (Shape s : dsHinh) {
            tong += s.getArea();
        }
        System.out.println("Tổng diện tích các hình: " + tong);
    }
}