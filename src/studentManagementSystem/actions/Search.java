package studentManagementSystem.actions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import studentManagementSystem.student.Student;


public class Search {
    public static void searchStudents(List<Student> students, HashSet<Integer> deletedIds, HashMap<Integer, Float> gpa, Integer Id) {
        if(deletedIds.contains(Id)){
            System.out.println("Student with ID " + Id + " has been deleted.");
            return;
        } else if (Id < 1 || Id > students.size()) {
            System.out.println("Student with ID " + Id + " does not exist.");
            return;
        }
        Student student = students.get(Id - 1);
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("GPA: " + gpa.get(Id));
        
    }
}