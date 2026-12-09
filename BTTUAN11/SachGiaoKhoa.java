package BTTUAN11;

import java.time.LocalDate;
import java.util.Scanner;

// Yêu cầu 2: Sách giáo khoa kế thừa lớp Sach
public class SachGiaoKhoa extends Sach {
    public static final String MOI = "Moi";
    public static final String CU = "Cu";

    private String tinhTrang; // "Mới" hoặc "Cũ"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    // Mới: số lượng * đơn giá; Cũ: số lượng * đơn giá * 50%
    @Override
    public void tinhThanhTien() {
        if (MOI.equals(tinhTrang)) {
            thanhTien = soLuong * donGia;
        } else {
            thanhTien = soLuong * donGia * 0.5;
        }
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        int chon;
        do {
            chon = nhapSoNguyen(sc, "Nhap tinh trang (1: Moi, 2: Cu): ");
        } while (chon != 1 && chon != 2);
        tinhTrang = (chon == 1) ? MOI : CU;
    }

    @Override
    public void xuat() {
        System.out.println("[SACH GIAO KHOA]");
        super.xuat();
        System.out.println("Tinh trang  : " + tinhTrang);
        System.out.println("Thanh tien  : " + dinhDangTien(getThanhTien()));
        System.out.println("----------------------------");
    }
}
