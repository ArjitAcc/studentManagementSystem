package studentManagementSystem.actions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import studentManagementSystem.student.Student;


public class Display {
    public static void displayStudents(List<Student> students, HashSet<Integer> deletedIds, HashMap<Integer, Float> gpa) {
        for (Student student : students) {
            if (!deletedIds.contains(student.getId())) {
                System.out.println("ID: " + student.getId());
                System.out.println("Name: " + student.getName());
                System.out.println("GPA: " + gpa.get(student.getId()));
            }
        }
    }
}
