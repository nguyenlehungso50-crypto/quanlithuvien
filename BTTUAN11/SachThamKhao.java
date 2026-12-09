package BTTUAN11;

import java.time.LocalDate;
import java.util.Scanner;

// Yêu cầu 2: Sách tham khảo kế thừa lớp Sach
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() { return thue; }
    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        }
    }

    // Thành tiền = số lượng * đơn giá + thuế
    @Override
    public void tinhThanhTien() {
        thanhTien = soLuong * donGia + thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        thue = nhapSoThuc(sc, "Nhap thue: ");
    }

    @Override
    public void xuat() {
        System.out.println("[SACH THAM KHAO]");
        super.xuat();
        System.out.println("Thue        : " + dinhDangTien(thue));
        System.out.println("Thanh tien  : " + dinhDangTien(getThanhTien()));
        System.out.println("----------------------------");
    }
}
