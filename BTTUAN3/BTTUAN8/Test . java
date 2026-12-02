package BTTUAN8;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        // Tạo sách bằng constructor đầy đủ tham số
        Sach s1 = new Sach("S001", "Lập trình Java", "Nguyễn Văn A", 2020, 10);
        System.out.println("=== Sách hợp lệ ===");
        s1.hienThiThongTin();

        // Kiểm tra setter: giá trị hợp lệ
        System.out.println("=== Sửa bằng setter (hợp lệ) ===");
        s1.setNamXuatBan(2022);
        s1.setSoLuong(15);
        s1.hienThiThongTin();

        // Kiểm tra setter: giá trị không hợp lệ (giá trị cũ được giữ nguyên)
        System.out.println("=== Sửa bằng setter (không hợp lệ) ===");
        s1.setNamXuatBan(3000);
        s1.setSoLuong(-5);
        s1.hienThiThongTin();

        // Tạo sách có dữ liệu sai ngay từ constructor
        System.out.println("=== Constructor với dữ liệu sai ===");
        Sach s2 = new Sach("S002", "Cấu trúc dữ liệu", "Trần Thị B", -1, -3);
        s2.hienThiThongTin();

        // Danh sách sách bằng ArrayList
        ArrayList<Sach> danhSach = new ArrayList<>();
        danhSach.add(s1);
        danhSach.add(s2);
        danhSach.add(new Sach("S003", "Cơ sở dữ liệu", "Lê Văn C", 2021, 8));

        System.out.println("=== Danh sách sách trong thư viện ===");
        for (Sach s : danhSach) {
            s.hienThiThongTin();
        }
        System.out.println("Tổng số đầu sách: " + danhSach.size());
    }
}
