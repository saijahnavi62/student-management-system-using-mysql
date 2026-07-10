import java.sql.SQLException;
import java.util.Scanner;

import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) throws SQLException {
        displayOptions();
    }
    public static void displayOptions() throws SQLException {
        StudentService studentService = new StudentService();
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 1 to add student");
        System.out.println("Enter 2 to view students");
        System.out.println("Enter 3 to search student");
        System.out.println("Enter 4 to delete student");
        System.out.println("Enter 5 to update student");
        System.out.println("Enter 6 to exit");
        int n = s.nextInt();
        switch(n){
            case 1 : studentService.addStudent(); displayOptions();
            case 2 : studentService.displayStudents(); displayOptions();
            case 3 : studentService.searchStudent(); displayOptions();
            case 4 : studentService.deleteStudent(); displayOptions();
            case 5 : studentService.updateStudent(); displayOptions();
            default: exit(0);
        }
    }
}