package BTTUAN11;

import java.time.LocalDate;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon;
        do {
            hienThiMenu();
            chon = docSoNguyen(sc, "Chon chuc nang: ");
            switch (chon) {
                case 1:
                    themSach(sc, ds);
                    break;
                case 2:
                    System.out.print("Nhap ma sach can xoa: ");
                    if (ds.xoa(sc.nextLine().trim())) {
                        System.out.println("Da xoa thanh cong.");
                    }
                    break;
                case 3:
                    capNhatSach(sc, ds);
                    break;
                case 4:
                    ds.xuatDanhSach();
                    break;
                case 5:
                    ds.thongKe();
                    break;
                case 6:
                    themDuLieuMau(ds);
                    break;
                case 7:
                    System.out.println("Tong tien cua tat ca sach trong thu vien: "
                            + Sach.dinhDangTien(ds.tinhTongTien()));
                    break;
                case 0:
                    System.out.println("Ket thuc chuong trinh.");
                    break;
                default:
                    System.out.println("Chuc nang khong hop le!");
            }
        } while (chon != 0);
        sc.close();
    }

    private static void hienThiMenu() {
        System.out.println("\n===== QUAN LY SACH THU VIEN =====");
        System.out.println("1. Them moi sach");
        System.out.println("2. Xoa sach");
        System.out.println("3. Cap nhat sach");
        System.out.println("4. Xuat danh sach");
        System.out.println("5. Thong ke theo loai sach");
        System.out.println("6. Them du lieu mau");
        System.out.println("7. Tinh tong tien tat ca sach trong thu vien");
        System.out.println("0. Thoat");
    }

    private static int docSoNguyen(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap mot so nguyen.");
            }
        }
    }

    private static void themSach(Scanner sc, DSSach ds) {
        int loai;
        do {
            loai = docSoNguyen(sc, "Chon loai (1: Sach giao khoa, 2: Sach tham khao): ");
        } while (loai != 1 && loai != 2);

        Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
        s.nhap(sc);
        if (ds.them(s)) {
            System.out.println("Da them sach thanh cong.");
        }
    }

    private static void capNhatSach(Scanner sc, DSSach ds) {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine().trim();
        Sach cu = ds.tim(ma);
        if (cu == null) {
            System.out.println("Khong tim thay sach co ma " + ma);
            return;
        }
        System.out.println("Nhap thong tin moi cho sach (ma sach duoc giu nguyen):");
        Sach moi = (cu instanceof SachGiaoKhoa) ? new SachGiaoKhoa() : new SachThamKhao();
        moi.nhap(sc);
        if (ds.capNhat(ma, moi)) {
            System.out.println("Da cap nhat thanh cong.");
        }
    }

    private static void themDuLieuMau(DSSach ds) {
        ds.them(new SachGiaoKhoa("GK01", LocalDate.of(2026, 9, 1), 50000, 10, "Giao Duc", SachGiaoKhoa.MOI));
        ds.them(new SachGiaoKhoa("GK02", LocalDate.of(2026, 9, 5), 40000, 20, "Kim Dong", SachGiaoKhoa.CU));
        ds.them(new SachThamKhao("TK01", LocalDate.of(2026, 10, 10), 120000, 4, "Tre", 20000));
        ds.them(new SachThamKhao("TK02", LocalDate.of(2026, 11, 3), 90000, 6, "Tong Hop", 15000));
        System.out.println("Da them du lieu mau (neu ma chua ton tai).");
    }
}
