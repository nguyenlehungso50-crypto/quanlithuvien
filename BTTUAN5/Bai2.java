package BTTUAN5;

import java.util.Scanner;

/**
 * Bài 2: Tính tổng số lượng và tổng giá trị sách bằng vòng lặp.
 */
public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            n = docSoNguyen(sc, "Nhập số lượng đầu sách (n > 0): ");
            if (n <= 0) {
                System.out.println("Số lượng phải lớn hơn 0. Vui lòng nhập lại!");
            }
        } while (n <= 0);

        String[] maSach = new String[n];
        String[] tenSach = new String[n];
        int[] soLuong = new int[n];
        double[] donGia = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập sách thứ " + (i + 1) + " ---");
            maSach[i] = docChuoiKhongRong(sc, "Mã sách: ");
            tenSach[i] = docChuoiKhongRong(sc, "Tên sách: ");

            while (true) {
                int sl = docSoNguyen(sc, "Số lượng: ");
                if (sl >= 0) {
                    soLuong[i] = sl;
                    break;
                }
                System.out.println("Số lượng không được âm. Vui lòng nhập lại!");
            }

            while (true) {
                double gia = docSoThuc(sc, "Đơn giá (VNĐ): ");
                if (gia >= 0) {
                    donGia[i] = gia;
                    break;
                }
                System.out.println("Đơn giá không được âm. Vui lòng nhập lại!");
            }
        }

        // Dùng vòng lặp for để tính tổng số lượng và tổng giá trị sách
        int tongSoLuong = 0;
        double tongGiaTri = 0;

        System.out.println("\n==================== THỐNG KÊ GIÁ TRỊ SÁCH ====================");
        System.out.printf("%-10s %-25s %-10s %-15s %-18s%n",
                "Mã sách", "Tên sách", "Số lượng", "Đơn giá", "Thành tiền");
        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            double thanhTien = soLuong[i] * donGia[i];
            tongSoLuong += soLuong[i];
            tongGiaTri += thanhTien;

            System.out.printf("%-10s %-25s %-10d %-15s %,.0f VNĐ%n",
                    maSach[i], tenSach[i], soLuong[i],
                    String.format("%,.0f VNĐ", donGia[i]), thanhTien);
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Tổng số lượng sách : " + tongSoLuong + " cuốn");
        System.out.printf("Tổng giá trị sách  : %,.0f VNĐ%n", tongGiaTri);

        sc.close();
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

    private static double docSoThuc(Scanner sc, String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số hợp lệ!");
            }
        }
    }
}
