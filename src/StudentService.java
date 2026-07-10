import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentService {
    Scanner scanner = new Scanner(System.in);
    public void addStudent(){
        Student student = new Student();

        System.out.println("Enter Student name");
        student.setName(scanner.next());

        System.out.println("Enter Student age");
        student.setAge(scanner.nextInt());

        System.out.println("Enter Student sem");
        student.setSem(scanner.nextInt());

        System.out.println("Enter Student dept");
        student.setDept(scanner.next());

        String sql = "INSERT INTO student (stud_name, age, sem, dept) VALUES (?, ?, ?, ?)";

        try {
            Connection connection = dbConnection.getConnection();
            if (connection != null) {
                PreparedStatement statement = connection.prepareStatement(sql);

                statement.setString(1,student.getName());
                statement.setInt(2,student.getAge());
                statement.setInt(3,student.getSem());
                statement.setString(4,student.getDept());

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void deleteStudent(){
        System.out.println("Enter student id to delete student");
        int id = scanner.nextInt();
        String sql = "DELETE from student where id = ?";
        try {
            Connection connection = dbConnection.getConnection();
            if (connection != null) {
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setInt(1,id);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

    }
    public void updateStudent() throws SQLException {
        System.out.println("Enter id to update student");
        int studId = scanner.nextInt();
        System.out.println("Enter 1 to update name 2 to update age 3 to update sem 4 to update dept");
        int option = scanner.nextInt();
        Connection connection = dbConnection.getConnection();
        if(option==1){
            System.out.println("Enter name");
            String n = scanner.next();
            String sql = "update student set stud_name = ? where id =?";
            assert connection != null;
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1,n);
            statement.setInt(2,studId);
            statement.executeUpdate();

        } else if (option==2) {
            System.out.println("Enter age");
            int n = scanner.nextInt();
            String sql = "update student set age = ? where id =?";
            assert connection != null;
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1,n);
            statement.setInt(2,studId);
            statement.executeUpdate();
        } else if (option==3) {
            System.out.println("Enter sem");
            int n = scanner.nextInt();
            String sql = "update student set sem = ? where id =?";
            assert connection != null;
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1,n);
            statement.setInt(2,studId);
            statement.executeUpdate();
        } else if (option==4) {
            System.out.println("Enter dept");
            String n = scanner.next();
            String sql = "update student set dept = ? where id =?";
            assert connection != null;
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1,n);
            statement.setInt(2,studId);
            statement.executeUpdate();
        } else {
            System.out.println("Enter correct option");
        }
        //String sql = "update "
    }
    public void searchStudent() {
        System.out.println("Enter id to search student");
        int id = scanner.nextInt();
        Connection connection = dbConnection.getConnection();
        try{
            if(connection!=null) {
                String sql = "select * from student where id =?";
                PreparedStatement statement = connection.prepareStatement(sql);
                statement.setInt(1, id);
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    System.out.println("ID: " + resultSet.getInt("id"));
                    System.out.println("Name: " + resultSet.getString("stud_name"));
                    System.out.println("Age: " + resultSet.getInt("age"));
                    System.out.println("Sem: " + resultSet.getInt("sem"));
                    System.out.println("Dept: " + resultSet.getString("dept"));
                } else {
                    System.out.println("Student not found");
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    public void displayStudents() {
        try {
            Connection connection = dbConnection.getConnection();
            if(connection!=null) {
                String sql = "select * from student";
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery();

                while (resultSet.next()) {
                    System.out.println("-------------------");
                    System.out.println("ID: " + resultSet.getInt("id"));
                    System.out.println("Name: " + resultSet.getString("stud_name"));
                    System.out.println("Age: " + resultSet.getInt("age"));
                    System.out.println("Sem: " + resultSet.getInt("sem"));
                    System.out.println("Dept: " + resultSet.getString("dept"));
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
            //throw new RuntimeException(e);
        }
    }
}
