package studentManagementSystem.actions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import studentManagementSystem.student.Student;

public class Delete {
    public static void deleteStudents(List<Student> students, HashSet<Integer> deletedIds, HashMap<Integer, Float> gpa, Integer Id) {
        if(deletedIds.contains(Id)){
            System.out.println("Student with ID " + Id + " has already been deleted.");
            return;
        } else if (Id < 1 || Id > students.size()) {
            System.out.println("Student with ID " + Id + " does not exist.");
            return;
        }
        students.set(Id - 1, null); // Help GC to free memory
        deletedIds.add(Id);
        gpa.remove(Id);
        System.out.println("Student with ID " + Id + " has been deleted.");
    }
}
