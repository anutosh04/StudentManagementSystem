import java.sql.*;
import java.util.*;

public class Main {

    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";        // change to your MySQL username
    static final String PASSWORD = "root";    // change to your MySQL password

    static Connection conn;

    public static void main(String[] args) {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("\n=== Student Management System ===");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> addStudent(sc);
                    case 2 -> viewStudents();
                    case 3 -> updateStudent(sc);
                    case 4 -> deleteStudent(sc);
                    case 5 -> {
                        System.out.println("Goodbye!");
                        conn.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addStudent(Scanner sc) throws SQLException {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter grade: ");
        String grade = sc.nextLine();

        String query = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, grade);
        ps.executeUpdate();

        System.out.println("✅ Student added successfully!");
    }

    static void viewStudents() throws SQLException {
        String query = "SELECT * FROM students";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        System.out.println("\nID | Name | Age | Grade");
        System.out.println("--------------------------");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " +
                    rs.getInt("age") + " | " + rs.getString("grade"));
        }
    }

    static void updateStudent(Scanner sc) throws SQLException {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new name: ");
        String name = sc.nextLine();
        System.out.print("Enter new age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new grade: ");
        String grade = sc.nextLine();

        String query = "UPDATE students SET name=?, age=?, grade=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, grade);
        ps.setInt(4, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("✅ Student updated!");
        else
            System.out.println("⚠️ No student found with that ID");
    }

    static void deleteStudent(Scanner sc) throws SQLException {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        String query = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("✅ Student deleted!");
        else
            System.out.println("⚠️ No student found with that ID");
    }
}
