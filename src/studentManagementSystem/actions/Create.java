package studentManagementSystem.actions;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import studentManagementSystem.student.RegularStudent;
import studentManagementSystem.student.ScholarshipStudent;
import studentManagementSystem.student.Student;

public class Create {
    public static void createStudent(List<Student> students, HashMap<Integer, Float> gpa, Scanner scanner) {
        System.out.println("Enter student type (regular (0) / scholarship (1)):");
            int studentType = Integer.parseInt(scanner.nextLine());
            if(studentType != 0 && studentType != 1) {
                System.out.println("Invalid student type. Please enter 0 for regular or 1 for scholarship.");
                return;
            }
            System.out.println("Enter student name:");
            String name = scanner.nextLine();
            System.out.println("Enter student GPA:");
            Float studentGPA = Float.parseFloat(scanner.nextLine());
            if(studentType == 1) {
                System.out.println("Enter Scholarship amount:");
                int scholarshipAmount = Integer.parseInt(scanner.nextLine());
                try {
                    ScholarshipStudent scholarshipStudent = new ScholarshipStudent(students.size() + 1, name, scholarshipAmount);
                    students.add(scholarshipStudent);

                    gpa.put(scholarshipStudent.getId(), studentGPA);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                RegularStudent regularStudent = new RegularStudent(students.size() + 1, name);
                students.add(regularStudent);
            }
        }
}
