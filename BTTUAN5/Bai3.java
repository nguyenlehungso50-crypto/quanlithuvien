package BTTUAN5;

import java.util.Scanner;

/**
 * Bài 3: Menu lặp đến khi chọn Thoát (tích hợp quản lý danh sách sách thư viện).
 */
public class Bai3 {
    private static final int MAX_SACH = 100;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] maSach = new String[MAX_SACH];
        String[] tenSach = new String[MAX_SACH];
        String[] tacGia = new String[MAX_SACH];
        int[] soLuong = new int[MAX_SACH];
        double[] donGia = new double[MAX_SACH];
        int soDauSach = 0;

        int chon;
        // Dùng vòng lặp do-while để menu chạy liên tục cho đến khi chọn 0 (Thoát)
        do {
            hienThiMenu();
            chon = docSoNguyen(sc, "Chọn chức năng (0-4): ");

            switch (chon) {
                case 1:
                    soDauSach = nhapDanhSachSach(sc, maSach, tenSach, tacGia, soLuong, donGia, soDauSach);
                    break;
                case 2:
                    hienThiDanhSach(maSach, tenSach, tacGia, soLuong, donGia, soDauSach);
                    break;
                case 3:
                    thongKeSoLuongVaGiaTri(soLuong, donGia, soDauSach);
                    break;
                case 4:
                    timSachTheoMa(sc, maSach, tenSach, tacGia, soLuong, donGia, soDauSach);
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình quản lý thư viện. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 0 đến 4.");
            }
        } while (chon != 0);

        sc.close();
    }

    private static void hienThiMenu() {
        System.out.println("\n========= MENU QUẢN LÝ THƯ VIỆN =========");
        System.out.println("1. Nhập n sách vào thư viện");
        System.out.println("2. Hiển thị danh sách sách");
        System.out.println("3. Tính tổng số lượng và tổng giá trị sách");
        System.out.println("4. Tìm sách theo mã");
        System.out.println("0. Thoát");
        System.out.println("=========================================");
    }

    private static int nhapDanhSachSach(
            Scanner sc,
            String[] maSach,
            String[] tenSach,
            String[] tacGia,
            int[] soLuong,
            double[] donGia,
            int soDauSachHienTai) {

        int choTrong = MAX_SACH - soDauSachHienTai;
        if (choTrong <= 0) {
            System.out.println("Danh sách đã đầy (" + MAX_SACH + " đầu sách)!");
            return soDauSachHienTai;
        }

        int n;
        do {
            n = docSoNguyen(sc, "Nhập số lượng đầu sách muốn thêm (1-" + choTrong + "): ");
            if (n <= 0 || n > choTrong) {
                System.out.println("Số lượng phải nằm trong khoảng 1 đến " + choTrong + "!");
            }
        } while (n <= 0 || n > choTrong);

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập sách thứ " + (soDauSachHienTai + 1) + " ---");
            String ma;
            while (true) {
                ma = docChuoiKhongRong(sc, "Mã sách: ");
                if (timViTriTheoMa(maSach, soDauSachHienTai, ma) == -1) {
                    break;
                }
                System.out.println("Mã sách đã tồn tại. Vui lòng nhập mã khác!");
            }

            maSach[soDauSachHienTai] = ma;
            tenSach[soDauSachHienTai] = docChuoiKhongRong(sc, "Tên sách: ");
            tacGia[soDauSachHienTai] = docChuoiKhongRong(sc, "Tác giả: ");
            soLuong[soDauSachHienTai] = docSoNguyenKhongAm(sc, "Số lượng: ");
            donGia[soDauSachHienTai] = docSoThucKhongAm(sc, "Đơn giá (VNĐ): ");
            soDauSachHienTai++;
        }

        System.out.println("Đã thêm " + n + " đầu sách thành công!");
        return soDauSachHienTai;
    }

    private static void hienThiDanhSach(
            String[] maSach,
            String[] tenSach,
            String[] tacGia,
            int[] soLuong,
            double[] donGia,
            int soDauSach) {

        if (soDauSach == 0) {
            System.out.println("Thư viện hiện chưa có sách nào.");
            return;
        }

        System.out.println("\n======================== DANH SÁCH SÁCH ========================");
        System.out.printf("%-10s %-25s %-20s %-10s %-15s%n",
                "Mã sách", "Tên sách", "Tác giả", "Số lượng", "Đơn giá");
        System.out.println("--------------------------------------------------------------------------------");
        for (int i = 0; i < soDauSach; i++) {
            System.out.printf("%-10s %-25s %-20s %-10d %,.0f VNĐ%n",
                    maSach[i], tenSach[i], tacGia[i], soLuong[i], donGia[i]);
        }
    }

    private static void thongKeSoLuongVaGiaTri(int[] soLuong, double[] donGia, int soDauSach) {
        if (soDauSach == 0) {
            System.out.println("Thư viện hiện chưa có sách để thống kê.");
            return;
        }

        int tongSoLuong = 0;
        double tongGiaTri = 0;
        for (int i = 0; i < soDauSach; i++) {
            tongSoLuong += soLuong[i];
            tongGiaTri += soLuong[i] * donGia[i];
        }

        System.out.println("\n--- THỐNG KÊ THƯ VIỆN ---");
        System.out.println("Số đầu sách        : " + soDauSach);
        System.out.println("Tổng số lượng sách : " + tongSoLuong + " cuốn");
        System.out.printf("Tổng giá trị sách  : %,.0f VNĐ%n", tongGiaTri);
    }

    private static void timSachTheoMa(
            Scanner sc,
            String[] maSach,
            String[] tenSach,
            String[] tacGia,
            int[] soLuong,
            double[] donGia,
            int soDauSach) {

        if (soDauSach == 0) {
            System.out.println("Thư viện hiện chưa có sách nào để tìm.");
            return;
        }

        String maCanTim = docChuoiKhongRong(sc, "Nhập mã sách cần tìm: ");
        int viTri = timViTriTheoMa(maSach, soDauSach, maCanTim);

        if (viTri == -1) {
            System.out.println("Không tìm thấy sách có mã \"" + maCanTim + "\".");
        } else {
            System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
            System.out.println("Mã sách  : " + maSach[viTri]);
            System.out.println("Tên sách : " + tenSach[viTri]);
            System.out.println("Tác giả  : " + tacGia[viTri]);
            System.out.println("Số lượng : " + soLuong[viTri]);
            System.out.printf("Đơn giá  : %,.0f VNĐ%n", donGia[viTri]);
        }
    }

    private static int timViTriTheoMa(String[] maSach, int soDauSach, String maCanTim) {
        for (int i = 0; i < soDauSach; i++) {
            if (maSach[i].equalsIgnoreCase(maCanTim)) {
                return i;
            }
        }
        return -1;
    }

    private static String docChuoiKhongRong(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Không được để trống. Vui lòng nhập lại!");
        }
    }

    private static int docSoNguyen(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số nguyên hợp lệ!");
            }
        }
    }

    private static int docSoNguyenKhongAm(Scanner sc, String thongBao) {
        while (true) {
            int val = docSoNguyen(sc, thongBao);
            if (val >= 0) {
                return val;
            }
            System.out.println("Giá trị không được âm. Vui lòng nhập lại!");
        }
    }

    private static double docSoThucKhongAm(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                double val = Double.parseDouble(sc.nextLine().trim());
                if (val >= 0) {
                    return val;
                }
                System.out.println("Giá trị không được âm. Vui lòng nhập lại!");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số hợp lệ!");
            }
        }
    }
}
