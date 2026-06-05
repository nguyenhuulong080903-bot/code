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
     * @param ls danh sách sinh viên hiện tại
     */
    public void findAndSort(ArrayList<Student> ls) {
        if (ls.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        ArrayList<Student> listFound = getListStudentByName(ls);
        if (listFound.isEmpty()) {
            System.out.println("No student found.");
        } else {
            // Sắp xếp theo tên A → Z dùng Comparator (overwrite compare())
            Collections.sort(listFound, new Comparator<Student>() {
                @Override
                public int compare(Student s1, Student s2) {
                    return s1.getStudentName().compareToIgnoreCase(s2.getStudentName());
                }
            });
            System.out.printf("%-20s%-15s%-15s\n", "Student name", "Semester", "Course Name");
            System.out.println("--------------------------------------------------");
            for (Student student : listFound) {
                student.print();
            }
        }
    }

    /**
     * Cho phép người dùng cập nhật hoặc xóa sinh viên theo ID.
     *
     * @param ls danh sách sinh viên hiện tại
     */
    public void updateOrDelete(ArrayList<Student> ls) {
        if (ls.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("Enter id: ");
        String id = validation.checkInputString();

        ArrayList<Student> listFound = getListStudentById(ls, id);
        if (listFound.isEmpty()) {
            System.out.println("No student found with id [" + id + "].");
            return;
        }

        Student student = selectStudentFromList(listFound);

        System.out.print("Do you want to update (U) or delete (D) student: ");
        if (validation.checkInputUD()) {
            updateStudent(ls, student);
        } else {
            ls.remove(student);
            System.out.println("Delete success.");
        }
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
    private void updateStudent(ArrayList<Student> ls, Student student) {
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
     * @param ls danh sách sinh viên
     * @return danh sách sinh viên khớp với tên tìm kiếm
     */
    private ArrayList<Student> getListStudentByName(ArrayList<Student> ls) {
        ArrayList<Student> listFound = new ArrayList<Student>();
        System.out.print("Enter name to search: ");
        String name = validation.checkInputString();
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
    private ArrayList<Student> getListStudentById(ArrayList<Student> ls, String id) {
        ArrayList<Student> listFound = new ArrayList<Student>();
        for (Student student : ls) {
            if (id.equalsIgnoreCase(student.getId())) {
                listFound.add(student);
            }
        }
        return listFound;
    }

    /**
     * Hiển thị danh sách tìm được và cho người dùng chọn một bản ghi.
     * Nếu chỉ có 1 bản ghi, tự động trả về luôn.
     *
     * @param listFound danh sách sinh viên tìm được
     * @return sinh viên được chọn
     */
    private Student selectStudentFromList(ArrayList<Student> listFound) {
        if (listFound.size() == 1) {
            return listFound.get(0);
        }
        System.out.println("Multiple records found. Please select one:");
        System.out.printf("%-10s%-20s%-15s%-15s\n", "No.", "Student name", "Semester", "Course Name");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < listFound.size(); i++) {
            Student student = listFound.get(i);
            System.out.printf("%-10d%-20s%-15s%-15s\n",
                    (i + 1),
                    student.getStudentName(),
                    student.getSemester(),
                    student.getCourseName());
        }
        System.out.print("Enter student number: ");
        int choice = validation.checkInputIntLimit(1, listFound.size());
        return listFound.get(choice - 1);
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
