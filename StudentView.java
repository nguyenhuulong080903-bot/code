package View;

import Controller.StudentController;
import model.Student;
import Util.Validation;
import java.util.ArrayList;

/**
 * StudentView - Điều phối vòng lặp chính và gọi các chức năng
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
                    controller.findAndSort(ls);
                    break;
                case 3:
                    controller.updateOrDelete(ls);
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
