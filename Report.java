package model;

/**
 * Report - Lưu trữ thông tin báo cáo theo sinh viên và khóa học
 *
 * @author THAYCACAC
 */
public class Report {

    private String studentName;
    private String courseName;
    private int totalCourse;

    /**
     * Khởi tạo không tham số
     */
    public Report() {
    }

    /**
     * Khởi tạo đầy đủ thông tin báo cáo
     *
     * @param studentName tên sinh viên
     * @param courseName  tên khóa học
     * @param totalCourse tổng số lần đăng ký khóa học
     */
    public Report(String studentName, String courseName, int totalCourse) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.totalCourse = totalCourse;
    }

    /**
     * @return tên sinh viên
     */
    public String getStudentName() {
        return studentName;
    }

    /**
     * @param studentName tên sinh viên
     */
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    /**
     * @return tên khóa học
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * @param courseName tên khóa học
     */
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    /**
     * @return tổng số lần đăng ký khóa học
     */
    public int getTotalCourse() {
        return totalCourse;
    }

    /**
     * @param totalCourse tổng số lần đăng ký khóa học
     */
    public void setTotalCourse(int totalCourse) {
        this.totalCourse = totalCourse;
    }
}
