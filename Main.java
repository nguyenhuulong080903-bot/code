package Main;

import View.StudentView;

/**
 * Main - Điểm khởi động chương trình quản lý sinh viên
 *
 * @author THAYCACAC
 */
public class Main {

    /**
     * Hàm main - khởi chạy chương trình
     *
     * @param args tham số dòng lệnh (không dùng)
     */
    public static void main(String[] args) {
        new StudentView().run();
    }
}
