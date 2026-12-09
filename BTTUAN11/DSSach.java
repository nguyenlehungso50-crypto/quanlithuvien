package BTTUAN11;

import java.util.ArrayList;

// Yêu cầu 3: lớp quản lý danh sách sách (thêm mới, xoá, cập nhật, thống kê)
public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // Tìm sách theo mã, trả về null nếu không có
    public Sach tim(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    // Thêm mới (không cho trùng mã)
    public boolean them(Sach s) {
        if (tim(s.getMaSach()) != null) {
            System.out.println("Ma sach " + s.getMaSach() + " da ton tai, khong the them.");
            return false;
        }
        danhSach.add(s);
        return true;
    }

    // Xoá theo mã sách
    public boolean xoa(String maSach) {
        Sach s = tim(maSach);
        if (s == null) {
            System.out.println("Khong tim thay sach co ma " + maSach);
            return false;
        }
        danhSach.remove(s);
        return true;
    }

    // Cập nhật: thay sách cũ (cùng mã) bằng sách mới
    public boolean capNhat(String maSach, Sach sachMoi) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                sachMoi.setMaSach(danhSach.get(i).getMaSach());
                danhSach.set(i, sachMoi);
                return true;
            }
        }
        System.out.println("Khong tim thay sach co ma " + maSach);
        return false;
    }

    public void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        System.out.println("\n===== DANH SACH SACH =====");
        for (Sach s : danhSach) {
            s.xuat();
        }
    }

    // Tính tổng tiền của tất cả các cuốn sách có trong thư viện
    public double tinhTongTien() {
        double tongTien = 0;
        for (Sach s : danhSach) {
            tongTien += s.getThanhTien();
        }
        return tongTien;
    }

    // Thống kê theo loại sách (giáo khoa và tham khảo)
    public void thongKe() {
        int dauGK = 0, slGK = 0;
        int dauTK = 0, slTK = 0;
        double tienGK = 0, tienTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                dauGK++;
                slGK += s.getSoLuong();
                tienGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                dauTK++;
                slTK += s.getSoLuong();
                tienTK += s.getThanhTien();
            }
        }

        System.out.println("\n===== THONG KE THEO LOAI SACH =====");
        System.out.println("Sach giao khoa: " + dauGK + " dau sach, " + slGK
                + " cuon, tong thanh tien " + Sach.dinhDangTien(tienGK));
        System.out.println("Sach tham khao: " + dauTK + " dau sach, " + slTK
                + " cuon, tong thanh tien " + Sach.dinhDangTien(tienTK));
        System.out.println("Tong cong     : " + (dauGK + dauTK) + " dau sach, "
                + (slGK + slTK) + " cuon, tong thanh tien " + Sach.dinhDangTien(tienGK + tienTK));
    }
}
