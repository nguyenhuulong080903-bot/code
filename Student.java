package model;

/**
 * Student - Lưu trữ thông tin sinh viên
 *
 * @author THAYCACAC
 */
public class Student {

    private String id;
    private String studentName;
    private String semester;
    private String courseName;

    /**
     * Khởi tạo không tham số
     */
    public Student() {
    }

    /**
     * Khởi tạo đầy đủ thông tin
     *
     * @param id          mã sinh viên
     * @param studentName tên sinh viên
     * @param semester    học kỳ
     * @param courseName  tên khóa học
     */
    public Student(String id, String studentName, String semester, String courseName) {
        this.id = id;
        this.studentName = studentName;
        this.semester = semester;
        this.courseName = courseName;
    }

    /**
     * @return mã sinh viên
     */
    public String getId() {
        return id;
    }

    /**
     * @param id mã sinh viên
     */
    public void setId(String id) {
        this.id = id;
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
     * @return học kỳ
     */
    public String getSemester() {
        return semester;
    }

    /**
     * @param semester học kỳ
     */
    public void setSemester(String semester) {
        this.semester = semester;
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
     * In thông tin sinh viên ra màn hình (tên | học kỳ | khóa học)
     */
    public void print() {
        System.out.printf("%-20s%-15s%-15s\n", studentName, semester, courseName);
    }
}
