import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentRegistration {

    // 1. CREATE: Register a new student
    public static void registerStudent(String name, String rollNo, String email, String course, String phone) {
        String query = "INSERT INTO students (name, roll_no, email, course, phone) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, rollNo);
            pstmt.setString(3, email);
            pstmt.setString(4, course);
            pstmt.setString(5, phone);
            
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("\nStudent registered successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Error saving data (Possible duplicate Roll No): " + e.getMessage());
        }
    }

    // 2. READ: View all registered students
    public static void viewStudents() {
        String query = "SELECT * FROM students";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            System.out.println("\n------------------------------------------- STUDENT LIST -------------------------------------------");
            System.out.printf("%-5s %-20s %-15s %-25s %-15s %-15s\n", "ID", "Name", "Roll No", "Email", "Course", "Phone");
            System.out.println("---------------------------------------------------------------------------------------------------------");
            
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d %-20s %-15s %-25s %-15s %-15s\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("roll_no"),
                        rs.getString("email"),
                        rs.getString("course"),
                        rs.getString("phone"));
            }
            if (!hasData) {
                System.out.println("No student records found.");
            }
            System.out.println("---------------------------------------------------------------------------------------------------------");
        } catch (SQLException e) {
            System.out.println("Error fetching data: " + e.getMessage());
        }
    }

    // 3. UPDATE: Update student details based on Roll No
    public static void updateStudent(String rollNo, String newEmail, String newCourse, String newPhone) {
        String query = "UPDATE students SET email = ?, course = ?, phone = ? WHERE roll_no = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, newEmail);
            pstmt.setString(2, newCourse);
            pstmt.setString(3, newPhone);
            pstmt.setString(4, rollNo);
            
            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("\nStudent data updated successfully!");
            } else {
                System.out.println("\nNo student found with the given Roll No.");
            }
        } catch (SQLException e) {
            System.out.println("Error updating data: " + e.getMessage());
        }
    }

    // 4. DELETE: Remove a student record
    public static void deleteStudent(String rollNo) {
        String query = "DELETE FROM students WHERE roll_no = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, rollNo);
            
            int rowsDeleted = pstmt.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("\nStudent record deleted successfully!");
            } else {
                System.out.println("\nNo student found with the given Roll No.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting data: " + e.getMessage());
        }
    }

    // Main Menu Driven Program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== STUDENT REGISTRATION SYSTEM (CRUD) =====");
            System.out.println("1. Register New Student (Create)");
            System.out.println("2. View All Students (Read)");
            System.out.println("3. Update Student Info (Update)");
            System.out.println("4. Delete Student Record (Delete)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            if (choice == 1) {
                System.out.print("Enter Name: "); String name = scanner.nextLine();
                System.out.print("Enter Roll No: "); String rollNo = scanner.nextLine();
                System.out.print("Enter Email: "); String email = scanner.nextLine();
                System.out.print("Enter Course: "); String course = scanner.nextLine();
                System.out.print("Enter Phone: "); String phone = scanner.nextLine();
                registerStudent(name, rollNo, email, course, phone);
                
            } else if (choice == 2) {
                viewStudents();
                
            } else if (choice == 3) {
                System.out.print("Enter Roll No of the student to update: ");
                String rollNo = scanner.nextLine();
                System.out.print("Enter New Email: "); String newEmail = scanner.nextLine();
                System.out.print("Enter New Course: "); String newCourse = scanner.nextLine();
                System.out.print("Enter New Phone: "); String newPhone = scanner.nextLine();
                updateStudent(rollNo, newEmail, newCourse, newPhone);
                
            } else if (choice == 4) {
                System.out.print("Enter Roll No of the student to delete: ");
                String rollNo = scanner.nextLine();
                System.out.print("Are you sure you want to delete this record? (yes/no): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("yes")) {
                    deleteStudent(rollNo);
                } else {
                    System.out.println("Deletion cancelled.");
                }
                
            } else if (choice == 5) {
                System.out.println("Exiting the application. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice! Please select between 1 and 5.");
            }
        }
        scanner.close();
    }
}