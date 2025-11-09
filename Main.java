// Aditi Lad
// 101299523
// COMP3005 - Assignment #3

// imports
import java.sql.*;

public class Main {
    // -- APPLICATION FUNCTIONS --

    // Retrieves and displays all records from the students table
    public void getAllStudents(Connection connection) {
        // store sql query in string for cleaner code
        String sql = "SELECT student_id, first_name, last_name, email, enrollment_date FROM students";

        // try-catch for PreparedStatement
        try(PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet resultSet = pstmt.executeQuery();

            // iterates through every attribute of students of table to display
            while (resultSet.next()) {
                System.out.print(resultSet.getInt("student_id")+" \t");
                System.out.print(resultSet.getString("first_name") + "\t");
                System.out.print(resultSet.getString("last_name") + "\t");
                System.out.print(resultSet.getString("email")+" \t");
                System.out.print(resultSet.getDate("enrollment_date") + "\n");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    // Inserts a new student record into the students table
    public void addStudent(Connection connection, String first_name, String last_name, String email, Date enrollment_date) {
        String sql = "INSERT INTO students (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?)";

        try(PreparedStatement pstmt = connection.prepareStatement(sql)) {
            // (?) stores as placeholder, for every (?) is associated value set by pstmt (in order)
            pstmt.setString(1,first_name);
            pstmt.setString(2,last_name);
            pstmt.setString(3,email);
            pstmt.setDate(4,enrollment_date);

            int rowsInserted = pstmt.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Updates the email address for a student with the specified student_id
    public void updateStudentEmail(Connection connection, int student_id, String new_email) {
        String sql = "UPDATE students SET email = ? WHERE student_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1,new_email);
            pstmt.setInt(2,student_id);

            // updates the table to show change
            int rowsInserted = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Deletes the record of the student with the specified student_id
    public void deleteStudent(Connection connection, int student_id) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try(PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, student_id);

            int rowsInserted = pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // -- MAIN FUNCTION --
    public static void main(String[] args) {
        // create connection between postgresql database and java maven file
        String url = "jdbc:postgresql://localhost:5432/school";
        String user = "postgres";
        String password = "aditi2005";

        // try-catch exception errors
        try {
            // connect to sql library class and create new database object: connection, statement, resultSet
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, user, password);

            // create object to pass through parameters to call functions
            Main students = new Main();

            // getAllStudents function
            System.out.println("Initial Database:");
            students.getAllStudents(connection);
            System.out.println();

            // addStudent function
            students.addStudent(connection, "Aditi", "Lad", "aditi.lad@example.com",Date.valueOf("2025-11-08"));
            System.out.println("Updated Database After Adding New Student:");
            students.getAllStudents(connection);
            System.out.println();

            // updateStudentEmail
            students.updateStudentEmail(connection, 4, "lad.aditi@example.com");
            System.out.println("Updated Database After Changing Email for Aditi:");
            students.getAllStudents(connection);
            System.out.println();

            // deleteStudent
            students.deleteStudent(connection, 4);
            System.out.println("Updated Database After Delete Student Aditi:");
            students.getAllStudents(connection);

            connection.close();
        } catch (SQLException e) {
            System.out.println("Database connection failed:");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Unexpected error:");
            e.printStackTrace();
        }

    }
}