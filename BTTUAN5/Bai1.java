package BTTUAN5;

import java.util.Scanner;

/**
 * Bài 1: Nhập n sách bằng vòng lặp (for, while, do-while).
 */
public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Dùng do-while để đảm bảo số lượng đầu sách n > 0
        int n;
        do {
            n = docSoNguyen(sc, "Nhập số lượng đầu sách (n > 0): ");
            if (n <= 0) {
                System.out.println("Số lượng phải lớn hơn 0. Vui lòng nhập lại!");
            }
        } while (n <= 0);

        String[] maSach = new String[n];
        String[] tenSach = new String[n];
        String[] tacGia = new String[n];
        int[] soLuong = new int[n];
        double[] donGia = new double[n];

        // Dùng vòng lặp for để nhập thông tin cho từng cuốn sách
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin sách thứ " + (i + 1) + " ---");

            maSach[i] = docChuoiKhongRong(sc, "Mã sách: ");
            tenSach[i] = docChuoiKhongRong(sc, "Tên sách: ");
            tacGia[i] = docChuoiKhongRong(sc, "Tác giả: ");

            // Dùng while để kiểm tra số lượng không âm
            while (true) {
                int sl = docSoNguyen(sc, "Số lượng: ");
                if (sl >= 0) {
                    soLuong[i] = sl;
                    break;
                }
                System.out.println("Số lượng không được âm. Vui lòng nhập lại!");
            }

            // Dùng while để kiểm tra đơn giá không âm
            while (true) {
                double gia = docSoThuc(sc, "Đơn giá (VNĐ): ");
                if (gia >= 0) {
                    donGia[i] = gia;
                    break;
                }
                System.out.println("Đơn giá không được âm. Vui lòng nhập lại!");
            }
        }

        // Hiển thị danh sách n sách đã nhập bằng vòng lặp for
        System.out.println("\n==================== DANH SÁCH SÁCH VỪA NHẬP ====================");
        System.out.printf("%-10s %-25s %-20s %-10s %-15s%n",
                "Mã sách", "Tên sách", "Tác giả", "Số lượng", "Đơn giá");
        System.out.println("--------------------------------------------------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-10s %-25s %-20s %-10d %,.0f VNĐ%n",
                    maSach[i], tenSach[i], tacGia[i], soLuong[i], donGia[i]);
        }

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
