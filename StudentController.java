package Controller;

import model.Report;
import model.Student;
import Util.Validation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * StudentController - Xử lý logic nghiệp vụ của sinh viên
 *
 * @author THAYCACAC
 */
public class StudentController {

    private final Validation validation;

    /**
     * Khởi tạo controller với đối tượng validation
     *
     * @param validation đối tượng Validation dùng chung
     */
    public StudentController(Validation validation) {
        this.validation = validation;
    }

    /**
     * Cho phép người dùng tạo sinh viên mới.
     * Nếu danh sách đã có >= 10 sinh viên, hỏi có muốn tiếp tục không.
     *
     * @param ls danh sách sinh viên hiện tại
     */
    public void createStudent(ArrayList<Student> ls) {
        if (ls.size() >= 10) {
            System.out.print("Do you want to continue (Y/N): ");
            if (!validation.checkInputYN()) {
                return;
            }
        }

        String id, name;

        while (true) {
            System.out.print("Enter id: ");
            id = validation.checkInputString();

            System.out.print("Enter name student: ");
            name = validation.checkInputName();

            if (!validation.checkIdExist(ls, id, name)) {
                String owner = validation.getStudentNameById(ls, id);
                System.out.println("ID [" + id + "] already belongs to \""
                        + owner + "\". Please re-enter ID and name.");
                continue;
            }
            break;
        }

        System.out.print("Enter semester: ");
        String semester = validation.checkInputSemester();

        System.out.print("Enter name course: ");
        String course = validation.checkInputCourse();

        if (!validation.checkStudentExist(ls, id, name, semester, course)) {
            System.out.println("Duplicate! This record (ID, name, semester, course) already exists.");
            return;
        }

        ls.add(new Student(id, name, semester, course));
        System.out.println("Add student success.");
    }

    /**
     * Tìm kiếm sinh viên theo tên (partial match) và sắp xếp kết quả A → Z.
     *
     * @param ls   danh sách sinh viên hiện tại
     * @param name từ khóa tìm kiếm (nhập từ View)
     * @return danh sách đã lọc và sắp xếp
     */
    public ArrayList<Student> findAndSort(ArrayList<Student> ls, String name) {
        ArrayList<Student> listFound = getListStudentByName(ls, name);
        Collections.sort(listFound, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return s1.getStudentName().compareToIgnoreCase(s2.getStudentName());
            }
        });
        return listFound;
    }

    /**
     * Xóa sinh viên khỏi danh sách.
     *
     * @param ls      danh sách sinh viên
     * @param student sinh viên cần xóa
     */
    public void deleteStudent(ArrayList<Student> ls, Student student) {
        ls.remove(student);
    }

    /**
     * Cập nhật thông tin sinh viên (gọi từ View sau khi chọn được sinh viên).
     *
     * @param ls      danh sách sinh viên
     * @param student sinh viên cần cập nhật
     */
    public void updateStudent(ArrayList<Student> ls, Student student) {
        update(ls, student);
    }

    /**
     * In báo cáo: tên sinh viên | khóa học | tổng số lần đăng ký khóa học đó.
     *
     * @param ls danh sách sinh viên hiện tại
     */
    public void report(ArrayList<Student> ls) {
        if (ls.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        ArrayList<Report> lr = buildReport(ls);
        System.out.printf("%-20s%-15s%-10s\n", "Student Name", "Course Name", "Total");
        System.out.println("---------------------------------------------");
        for (Report report : lr) {
            System.out.printf("%-20s%-15s%-10d\n",
                    report.getStudentName(),
                    report.getCourseName(),
                    report.getTotalCourse());
        }
    }

    /**
     * Xử lý cập nhật thông tin sinh viên.
     *
     * @param ls      danh sách sinh viên
     * @param student sinh viên cần cập nhật
     */
    private void update(ArrayList<Student> ls, Student student) {
        System.out.print("Enter id: ");
        String idNew = validation.checkInputString();

        System.out.print("Enter name student: ");
        String nameNew = validation.checkInputName();

        System.out.print("Enter semester: ");
        String semesterNew = validation.checkInputSemester();

        System.out.print("Enter name course: ");
        String courseNew = validation.checkInputCourse();

        if (!validation.checkChangeInfomation(student, idNew, nameNew, semesterNew, courseNew)) {
            System.out.println("Nothing changed. Update cancelled.");
            return;
        }

        if (!idNew.equalsIgnoreCase(student.getId())) {
            if (!validation.checkIdExist(ls, idNew, nameNew)) {
                String owner = validation.getStudentNameById(ls, idNew);
                System.out.println("ID [" + idNew + "] already belongs to \""
                        + owner + "\". Update cancelled.");
                return;
            }
        }

        if (!validation.checkStudentExist(ls, idNew, nameNew, semesterNew, courseNew)) {
            System.out.println("Duplicate! This record already exists. Update cancelled.");
            return;
        }

        student.setId(idNew);
        student.setStudentName(nameNew);
        student.setSemester(semesterNew);
        student.setCourseName(courseNew);
        System.out.println("Update success.");
    }

    /**
     * Tìm sinh viên theo tên hoặc một phần tên (không phân biệt hoa thường).
     *
     * @param ls   danh sách sinh viên
     * @param name từ khóa tìm kiếm
     * @return danh sách sinh viên khớp
     */
    private ArrayList<Student> getListStudentByName(ArrayList<Student> ls, String name) {
        ArrayList<Student> listFound = new ArrayList<Student>();
        for (Student student : ls) {
            if (student.getStudentName().toLowerCase().contains(name.toLowerCase())) {
                listFound.add(student);
            }
        }
        return listFound;
    }

    /**
     * Tìm tất cả bản ghi có id khớp (không phân biệt hoa thường).
     *
     * @param ls danh sách sinh viên
     * @param id mã sinh viên cần tìm
     * @return danh sách sinh viên có id khớp
     */
    public ArrayList<Student> getListStudentById(ArrayList<Student> ls, String id) {
        ArrayList<Student> listFound = new ArrayList<Student>();
        for (Student student : ls) {
            if (id.equalsIgnoreCase(student.getId())) {
                listFound.add(student);
            }
        }
        return listFound;
    }

    /**
     * Xây dựng danh sách báo cáo: group theo (studentName, courseName) và đếm số lần.
     *
     * @param ls danh sách sinh viên
     * @return danh sách báo cáo đã tổng hợp
     */
    private ArrayList<Report> buildReport(ArrayList<Student> ls) {
        ArrayList<Report> lr = new ArrayList<Report>();
        for (Student student : ls) {
            String studentName = student.getStudentName();
            String courseName = student.getCourseName();

            if (!validation.checkReportExist(lr, studentName, courseName)) {
                continue; // Cặp (tên, khóa học) này đã có trong báo cáo
            }

            // Đếm số lần sinh viên này đăng ký khóa học này
            int total = 0;
            for (Student s : ls) {
                if (studentName.equalsIgnoreCase(s.getStudentName())
                        && courseName.equalsIgnoreCase(s.getCourseName())) {
                    total++;
                }
            }

            lr.add(new Report(studentName, courseName, total));
        }
        return lr;
    }
}
