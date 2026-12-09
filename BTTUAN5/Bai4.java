package BTTUAN5;

import java.util.Scanner;

/**
 * Bài 4: Tìm sách theo mã bằng vòng lặp.
 */
public class Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Danh sách sách mẫu trong thư viện
        String[] maSach = {"S001", "S002", "S003", "S004", "S005"};
        String[] tenSach = {
            "Lập trình Java",
            "Cấu trúc dữ liệu",
            "Cơ sở dữ liệu",
            "Mạng máy tính",
            "Hệ điều hành"
        };
        String[] tacGia = {
            "Nguyễn Văn A",
            "Trần Thị B",
            "Lê Văn C",
            "Phạm Thị D",
            "Hoàng Văn E"
        };
        int[] soLuong = {10, 5, 8, 12, 6};
        double[] donGia = {85000, 95000, 110000, 78000, 105000};

        // In danh sách sách hiện có
        System.out.println("==================== DANH SÁCH SÁCH HIỆN CÓ ====================");
        System.out.printf("%-10s %-22s %-18s %-10s %-15s%n",
                "Mã sách", "Tên sách", "Tác giả", "Số lượng", "Đơn giá");
        System.out.println("--------------------------------------------------------------------------------");
        for (int i = 0; i < maSach.length; i++) {
            System.out.printf("%-10s %-22s %-18s %-10d %,.0f VNĐ%n",
                    maSach[i], tenSach[i], tacGia[i], soLuong[i], donGia[i]);
        }

        // Cho phép tìm kiếm lặp lại đến khi người dùng không muốn tìm nữa
        String tiepTuc;
        do {
            System.out.print("\nNhập mã sách cần tìm: ");
            String maCanTim = sc.nextLine().trim();

            boolean timThay = false;
            for (int i = 0; i < maSach.length; i++) {
                if (maSach[i].equalsIgnoreCase(maCanTim)) {
                    System.out.println("--- Đã tìm thấy sách ---");
                    System.out.println("Mã sách  : " + maSach[i]);
                    System.out.println("Tên sách : " + tenSach[i]);
                    System.out.println("Tác giả  : " + tacGia[i]);
                    System.out.println("Số lượng : " + soLuong[i]);
                    System.out.printf("Đơn giá  : %,.0f VNĐ%n", donGia[i]);
                    timThay = true;
                    break;
                }
            }

            if (!timThay) {
                System.out.println("Không tìm thấy sách có mã \"" + maCanTim + "\" trong thư viện.");
            }

            System.out.print("Bạn có muốn tìm mã sách khác không? (y/n): ");
            tiepTuc = sc.nextLine().trim();
        } while (tiepTuc.equalsIgnoreCase("y"));

        System.out.println("Kết thúc chức năng tìm kiếm.");
        sc.close();
    }
}
