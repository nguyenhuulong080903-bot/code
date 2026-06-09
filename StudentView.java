package View;

import Controller.StudentController;
import model.Student;
import Util.Validation;
import java.util.ArrayList;

/**
 * StudentView - Điều phối vòng lặp chính, hiển thị và nhận input
 *
 * @author THAYCACAC
 */
public class StudentView {

    private final Validation validation = new Validation();
    private final StudentController controller = new StudentController(validation);

    /**
     * Hiển thị menu chính của chương trình
     */
    public void showMenu() {
        System.out.println("=========================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("=========================================");
        System.out.println(" 1. Create");
        System.out.println(" 2. Find and Sort");
        System.out.println(" 3. Update/Delete");
        System.out.println(" 4. Report");
        System.out.println(" 5. Exit");
        System.out.println("=========================================");
        System.out.print(" Enter your choice: ");
    }

    /**
     * Khởi tạo dữ liệu mẫu ban đầu
     *
     * @return danh sách sinh viên mẫu
     */
    private ArrayList<Student> initData() {
        ArrayList<Student> ls = new ArrayList<Student>();
        ls.add(new Student("1", "Pham Ngoc Hoa", "Spring", "java"));
        ls.add(new Student("2", "Do Quang Hiep", "Summer", ".net"));
        ls.add(new Student("3", "Nguyen Xuan Cuong", "Spring", "c/c++"));
        return ls;
    }

    /**
     * Xử lý chức năng Find and Sort:
     * nhận tên từ người dùng, gọi controller, in kết quả
     *
     * @param ls danh sách sinh viên
     */
    private void handleFindAndSort(ArrayList<Student> ls) {
        if (ls.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        System.out.print("Enter name to search: ");
        String name = validation.checkInputString();

        ArrayList<Student> listFound = controller.findAndSort(ls, name);
        if (listFound.isEmpty()) {
            System.out.println("No student found.");
        } else {
            System.out.printf("%-20s%-15s%-15s\n", "Student name", "Semester", "Course Name");
            System.out.println("--------------------------------------------------");
            for (Student student : listFound) {
                student.print();
            }
        }
    }

    /**
     * Xử lý chức năng Update/Delete:
     * nhận ID, hiển thị danh sách tìm được, cho chọn rồi hỏi U/D
     *
     * @param ls danh sách sinh viên
     */
    private void handleUpdateOrDelete(ArrayList<Student> ls) {
        if (ls.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("Enter id: ");
        String id = validation.checkInputString();

        ArrayList<Student> listFound = controller.getListStudentById(ls, id);
        if (listFound.isEmpty()) {
            System.out.println("No student found with id [" + id + "].");
            return;
        }

        Student student = selectStudentFromList(listFound);

        System.out.print("Do you want to update (U) or delete (D) student: ");
        if (validation.checkInputUD()) {
            controller.updateStudent(ls, student);
        } else {
            controller.deleteStudent(ls, student);
            System.out.println("Delete success.");
        }
    }

    /**
     * Hiển thị danh sách và cho người dùng chọn một sinh viên.
     * Nếu chỉ có 1 bản ghi thì tự động chọn luôn.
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
            Student s = listFound.get(i);
            System.out.printf("%-10d%-20s%-15s%-15s\n",
                    (i + 1), s.getStudentName(), s.getSemester(), s.getCourseName());
        }
        System.out.print("Enter student number: ");
        int choice = validation.checkInputIntLimit(1, listFound.size());
        return listFound.get(choice - 1);
    }

    /**
     * Vòng lặp chính của chương trình — hiển thị menu và xử lý lựa chọn
     */
    public void run() {
        ArrayList<Student> ls = initData();

        while (true) {
            showMenu();
            int choice = validation.checkInputIntLimit(1, 5);

            switch (choice) {
                case 1:
                    controller.createStudent(ls);
                    break;
                case 2:
                    handleFindAndSort(ls);
                    break;
                case 3:
                    handleUpdateOrDelete(ls);
                    break;
                case 4:
                    controller.report(ls);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }
}
