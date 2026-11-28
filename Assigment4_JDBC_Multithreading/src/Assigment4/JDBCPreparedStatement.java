package Assigment4;
import java.sql.*;

import java.util.Scanner;

public class JDBCPreparedStatement {

    
    static final String URL = "jdbc:mysql://localhost:3306/Students";
    static final String USER = "root";
    static final String PASSWORD = "cdacacts";

  
    public static void insertStudent(Connection con, Scanner sc) {
        String sql = "INSERT INTO Student (studentId, studentName, course, marks) "
                   + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setDouble(4, marks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully.");
            }

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

   
    public static void displayStudents(Connection con) {
        String sql = "SELECT * FROM Student";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Student Details ---");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("studentId") +
                    ", Name: " + rs.getString("studentName") +
                    ", Course: " + rs.getString("course") +
                    ", Marks: " + rs.getDouble("marks")
                );
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }

    
    public static void searchStudent(Connection con, Scanner sc) {
        String sql = "SELECT * FROM Student WHERE studentId = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID to search: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\nStudent Found:");
                    System.out.println("ID: " + rs.getInt("studentId"));
                    System.out.println("Name: " + rs.getString("studentName"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("Marks: " + rs.getDouble("marks"));
                } else {
                    System.out.println("Student not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

   
    public static void updateStudent(Connection con, Scanner sc) {
        String sql = "UPDATE Student SET studentName = ?, course = ?, marks = ? "
                   + "WHERE studentId = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setDouble(3, marks);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully.");
            } else {
                System.out.println("Student not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

   
    public static void deleteStudent(Connection con, Scanner sc) {
        String sql = "DELETE FROM Student WHERE studentId = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID to delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student not found.");
            }

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
           
            Class.forName("com.mysql.cj.jdbc.Driver");

          
            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD);

            System.out.println("Database connected successfully.");

            int choice;

            do {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertStudent(con, sc);
                        break;

                    case 2:
                        displayStudents(con);
                        break;

                    case 3:
                        searchStudent(con, sc);
                        break;

                    case 4:
                        updateStudent(con, sc);
                        break;

                    case 5:
                        deleteStudent(con, sc);
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 6);

            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Database Connection Error: "
                    + e.getMessage());

        } finally {
            sc.close();
        }
    }
}
