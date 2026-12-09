package BTTUAN11;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

// Yêu cầu 2: lớp trừu tượng Sach hiện thực (implements) interface IThanhTien
public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected LocalDate ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;
    protected double thanhTien;

    public Sach() {
    }

    public Sach(String maSach, LocalDate ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    // Getter và Setter
    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public LocalDate getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(LocalDate ngayNhap) { this.ngayNhap = ngayNhap; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        }
    }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        }
    }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    // Luôn tính lại thành tiền trước khi trả về để không bị sai khi đã sửa dữ liệu
    public double getThanhTien() {
        tinhThanhTien();
        return thanhTien;
    }

    // Nhập thông tin chung
    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine().trim();
        ngayNhap = nhapNgay(sc);
        donGia = nhapSoThuc(sc, "Nhap don gia: ");
        soLuong = nhapSoNguyen(sc, "Nhap so luong: ");
        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine().trim();
    }

    // Xuất thông tin chung
    public void xuat() {
        System.out.println("Ma sach     : " + maSach);
        System.out.println("Ngay nhap   : " + ngayNhap.getDayOfMonth() + "/"
                + ngayNhap.getMonthValue() + "/" + ngayNhap.getYear());
        System.out.println("Don gia     : " + dinhDangTien(donGia));
        System.out.println("So luong    : " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
    }

    // ===== Các hàm hỗ trợ =====
    public static String dinhDangTien(double tien) {
        return String.format("%,.0f VND", tien);
    }

    public static int nhapSoNguyen(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                int so = Integer.parseInt(sc.nextLine().trim());
                if (so >= 0) {
                    return so;
                }
            } catch (NumberFormatException e) {
                // bỏ qua, nhập lại
            }
            System.out.println("Gia tri khong hop le, vui long nhap lai (so nguyen khong am).");
        }
    }

    public static double nhapSoThuc(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                double so = Double.parseDouble(sc.nextLine().trim());
                if (so >= 0) {
                    return so;
                }
            } catch (NumberFormatException e) {
                // bỏ qua, nhập lại
            }
            System.out.println("Gia tri khong hop le, vui long nhap lai (so khong am).");
        }
    }

    public static LocalDate nhapNgay(Scanner sc) {
        while (true) {
            try {
                System.out.print("Nhap ngay nhap - ngay: ");
                int ngay = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Nhap ngay nhap - thang: ");
                int thang = Integer.parseInt(sc.nextLine().trim());
                System.out.print("Nhap ngay nhap - nam: ");
                int nam = Integer.parseInt(sc.nextLine().trim());
                return LocalDate.of(nam, thang, ngay);
            } catch (NumberFormatException | DateTimeException e) {
                System.out.println("Ngay thang khong hop le, vui long nhap lai.");
            }
        }
    }
}
