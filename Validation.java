package Util;

import model.Student;
import model.Report;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Validation - Lớp tiện ích xử lý nhập liệu và kiểm tra dữ liệu
 *
 * @author THAYCACAC
 */
public class Validation {

    private final Scanner in = new Scanner(System.in);

    /**
     * Kiểm tra người dùng nhập số nguyên trong khoảng [min, max].
     * Lặp lại cho đến khi nhập đúng.
     *
     * @param min giá trị nhỏ nhất hợp lệ
     * @param max giá trị lớn nhất hợp lệ
     * @return số nguyên hợp lệ trong [min, max]
     */
    public int checkInputIntLimit(int min, int max) {
        while (true) {
            try {
                int result = Integer.parseInt(in.nextLine().trim());
                if (result < min || result > max) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println("Please input number in range [" + min + ", " + max + "]");
                System.out.print("Enter again: ");
            }
        }
    }

    /**
     * Kiểm tra người dùng nhập chuỗi không rỗng.
     * Lặp lại cho đến khi nhập đúng.
     *
     * @return chuỗi không rỗng sau khi trim
     */
    public String checkInputString() {
        while (true) {
            String result = in.nextLine().trim();
            if (result.isEmpty()) {
                System.out.println("Input must not be empty.");
                System.out.print("Enter again: ");
            } else {
                return result;
            }
        }
    }

    /**
     * Kiểm tra người dùng nhập tên sinh viên hợp lệ.
     * Tên chỉ được chứa chữ cái và khoảng trắng (không có số, ký tự đặc biệt).
     * Lặp lại cho đến khi nhập đúng.
     *
     * @return tên sinh viên hợp lệ
     */
    public String checkInputName() {
        while (true) {
            String result = checkInputString();
            if (result.matches("[a-zA-Z ]+")) {
                return result;
            }
            System.out.println("Name must contain only letters and spaces.");
            System.out.print("Enter again: ");
        }
    }

    /**
     * Kiểm tra người dùng nhập Y hoặc N (không phân biệt hoa thường).
     * Lặp lại cho đến khi nhập đúng.
     *
     * @return true nếu nhập Y, false nếu nhập N
     */
    public boolean checkInputYN() {
        while (true) {
            String result = checkInputString();
            if (result.equalsIgnoreCase("Y")) {
                return true;
            }
            if (result.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Please input Y or N.");
            System.out.print("Enter again: ");
        }
    }

    /**
     * Kiểm tra người dùng nhập U hoặc D (không phân biệt hoa thường).
     * Lặp lại cho đến khi nhập đúng.
     *
     * @return true nếu nhập U (update), false nếu nhập D (delete)
     */
    public boolean checkInputUD() {
        while (true) {
            String result = checkInputString();
            if (result.equalsIgnoreCase("U")) {
                return true;
            }
            if (result.equalsIgnoreCase("D")) {
                return false;
            }
            System.out.println("Please input U or D.");
            System.out.print("Enter again: ");
        }
    }

    /**
     * Kiểm tra người dùng nhập học kỳ hợp lệ (Spring / Summer / Fall).
     * Lặp lại cho đến khi nhập đúng.
     *
     * @return học kỳ hợp lệ
     */
    public String checkInputSemester() {
        while (true) {
            String result = checkInputString();
            if (result.equalsIgnoreCase("spring")
                    || result.equalsIgnoreCase("summer")
                    || result.equalsIgnoreCase("fall")) {
                return result;
            }
            System.out.println("There are only three semesters: Spring, Summer, Fall");
            System.out.print("Enter again: ");
        }
    }

    /**
     * Kiểm tra người dùng nhập tên khóa học hợp lệ (Java / .Net / C/C++).
     * Lặp lại cho đến khi nhập đúng.
     *
     * @return tên khóa học hợp lệ
     */
    public String checkInputCourse() {
        while (true) {
            String result = checkInputString();
            if (result.equalsIgnoreCase("java")
                    || result.equalsIgnoreCase(".net")
                    || result.equalsIgnoreCase("c/c++")) {
                return result;
            }
            System.out.println("There are only three courses: Java, .Net, C/C++");
            System.out.print("Enter again: ");
        }
    }

    /**
     * Kiểm tra id và name có hợp lệ không.
     * Trả về true nếu id chưa tồn tại HOẶC id đã tồn tại với đúng tên đó.
     * Trả về false nếu id đã tồn tại nhưng thuộc về tên KHÁC.
     *
     * @param ls   danh sách sinh viên hiện tại
     * @param id   mã sinh viên cần kiểm tra
     * @param name tên sinh viên cần kiểm tra
     * @return true nếu hợp lệ, false nếu xung đột
     */
    public boolean checkIdExist(ArrayList<Student> ls, String id, String name) {
        for (Student student : ls) {
            if (id.equalsIgnoreCase(student.getId())
                    && !name.equalsIgnoreCase(student.getStudentName())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Lấy tên sinh viên đang sở hữu id này (dùng để hiển thị thông báo lỗi).
     *
     * @param ls danh sách sinh viên
     * @param id mã sinh viên cần tìm
     * @return tên sinh viên nếu tìm thấy, chuỗi rỗng nếu không có
     */
    public String getStudentNameById(ArrayList<Student> ls, String id) {
        for (Student student : ls) {
            if (id.equalsIgnoreCase(student.getId())) {
                return student.getStudentName();
            }
        }
        return "";
    }

    /**
     * Kiểm tra bản ghi (id + name + semester + course) đã tồn tại chưa.
     * Trả về true nếu chưa tồn tại (có thể thêm/sửa).
     * Trả về false nếu đã tồn tại trùng hoàn toàn.
     *
     * @param ls          danh sách sinh viên
     * @param id          mã sinh viên
     * @param studentName tên sinh viên
     * @param semester    học kỳ
     * @param courseName  tên khóa học
     * @return true nếu chưa trùng, false nếu đã trùng
     */
    public boolean checkStudentExist(ArrayList<Student> ls, String id,
            String studentName, String semester, String courseName) {
        for (Student student : ls) {
            if (id.equalsIgnoreCase(student.getId())
                    && studentName.equalsIgnoreCase(student.getStudentName())
                    && semester.equalsIgnoreCase(student.getSemester())
                    && courseName.equalsIgnoreCase(student.getCourseName())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Kiểm tra báo cáo có trùng lặp không.
     * Trả về true nếu cặp (tên, khóa học) chưa có trong báo cáo.
     *
     * @param lr     danh sách báo cáo
     * @param name   tên sinh viên
     * @param course tên khóa học
     * @return true nếu chưa tồn tại, false nếu đã tồn tại
     */
    public boolean checkReportExist(ArrayList<Report> lr, String name, String course) {
        for (Report report : lr) {
            if (name.equalsIgnoreCase(report.getStudentName())
                    && course.equalsIgnoreCase(report.getCourseName())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Kiểm tra thông tin có thay đổi so với bản gốc không.
     * Trả về true nếu có ít nhất một trường thay đổi.
     *
     * @param student  đối tượng sinh viên gốc
     * @param id       id mới
     * @param name     tên mới
     * @param semester học kỳ mới
     * @param course   khóa học mới
     * @return true nếu có thay đổi, false nếu không thay đổi gì
     */
    public boolean checkChangeInfomation(Student student, String id,
            String name, String semester, String course) {
        return !(id.equalsIgnoreCase(student.getId())
                && name.equalsIgnoreCase(student.getStudentName())
                && semester.equalsIgnoreCase(student.getSemester())
                && course.equalsIgnoreCase(student.getCourseName()));
    }
}
