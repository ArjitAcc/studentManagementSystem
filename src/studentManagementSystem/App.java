package studentManagementSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import studentManagementSystem.actions.Create;
import studentManagementSystem.actions.Delete;
import studentManagementSystem.actions.Display;
import studentManagementSystem.actions.Search;
import studentManagementSystem.student.Student;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        HashMap<Integer, Float> gpa = new HashMap<>();
        HashSet<Integer> deletedIds = new HashSet<>();

        while(true){
            System.out.println("Do you want to end the program? (yes (y) / no (anything else)):");
            String wantsToEnd = scanner.nextLine();
            System.out.println(wantsToEnd.equals("y"));
            if(!wantsToEnd.equalsIgnoreCase("yes") && !wantsToEnd.equalsIgnoreCase("y")) {
                System.out.println("Exiting the program.");
                break;
            }
            System.out.println("Select 0 to add a student, 1 to display all students, 2 to search a student using ID, 3 to delete a student:");
            int action = Integer.parseInt(scanner.nextLine());
            if(action < 0 || action > 3) {
                System.out.println("Invalid action. Please select a valid option.");
                continue;
            }
            if(action == 0) {
                Create.createStudent(students, gpa, scanner);
            } else if(action == 1) {
                Display.displayStudents(students, deletedIds, gpa);
            } else if(action == 2) {
                System.out.println("Enter student ID to search:");
                int Id = Integer.parseInt(scanner.nextLine());
                Search.searchStudents(students, deletedIds, gpa, Id);
            } else if(action == 3) {
                System.out.println("Enter student ID to delete:");
                int Id = Integer.parseInt(scanner.nextLine());
                Delete.deleteStudents(students, deletedIds, gpa, Id);
            }
            
        }
        scanner.close();
    }
}
