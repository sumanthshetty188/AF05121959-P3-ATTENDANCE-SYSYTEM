import java.sql.*;

public class AttendanceDAO {

    // ==================== ADD STUDENT ====================
    public void addStudent(int id, String name) {
        String sql = "INSERT INTO students (id, name) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.executeUpdate();
            System.out.println("Student '" + name + "' added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // ==================== VIEW ALL STUDENTS ====================
    public void viewAllStudents() {
        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Student List ---");
            System.out.printf("%-5s %-25s%n", "ID", "Name");
            System.out.println("------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("name"));
            }
            if (!found) System.out.println("No students found.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================== MARK ATTENDANCE ====================
    public void markAttendance(int studentId, String status) {
        // Check if student exists
        String checkSql = "SELECT name FROM students WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement checkPs = con.prepareStatement(checkSql)) {

            checkPs.setInt(1, studentId);
            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Student ID not found!");
                return;
            }

            String studentName = rs.getString("name");

            // Make sure status is valid
            if (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent")) {
                System.out.println("Invalid status! Use 'Present' or 'Absent'.");
                return;
            }

            // Insert attendance record for today
            String sql = "INSERT INTO attendance (student_id, date, status) VALUES (?, CURDATE(), ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setString(2, status);
            ps.executeUpdate();

            System.out.println("Attendance marked: " + studentName + " - " + status);

        } catch (SQLException e) {
            System.out.println("Error marking attendance: " + e.getMessage());
        }
    }

    // ==================== VIEW ATTENDANCE REPORT ====================
    public void viewAttendanceReport() {
        String sql = "SELECT s.id, s.name, a.date, a.status " +
                     "FROM attendance a " +
                     "JOIN students s ON a.student_id = s.id " +
                     "ORDER BY a.date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Attendance Report ---");
            System.out.printf("%-5s %-20s %-12s %-10s%n", "ID", "Name", "Date", "Status");
            System.out.println("--------------------------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-20s %-12s %-10s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDate("date").toString(),
                        rs.getString("status"));
            }
            if (!found) System.out.println("No attendance records found.");

        } catch (SQLException e) {
            System.out.println("Error fetching report: " + e.getMessage());
        }
    }

    // ==================== CALCULATE ATTENDANCE PERCENTAGE ====================
    public void calculateAttendancePercentage(int studentId) {
        // Get student name
        String nameSql = "SELECT name FROM students WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement namePs = con.prepareStatement(nameSql)) {

            namePs.setInt(1, studentId);
            ResultSet nameRs = namePs.executeQuery();

            if (!nameRs.next()) {
                System.out.println("Student ID not found!");
                return;
            }
            String name = nameRs.getString("name");

            // Count total and present days
            String totalSql   = "SELECT COUNT(*) AS total FROM attendance WHERE student_id = ?";
            String presentSql = "SELECT COUNT(*) AS present FROM attendance WHERE student_id = ? AND status = 'Present'";

            PreparedStatement totalPs = con.prepareStatement(totalSql);
            totalPs.setInt(1, studentId);
            ResultSet totalRs = totalPs.executeQuery();
            int total = 0;
            if (totalRs.next()) total = totalRs.getInt("total");

            PreparedStatement presentPs = con.prepareStatement(presentSql);
            presentPs.setInt(1, studentId);
            ResultSet presentRs = presentPs.executeQuery();
            int present = 0;
            if (presentRs.next()) present = presentRs.getInt("present");

            if (total == 0) {
                System.out.println("No attendance records for " + name + ".");
                return;
            }

            double percentage = ((double) present / total) * 100;

            System.out.println("\n--- Attendance Percentage ---");
            System.out.println("Student   : " + name);
            System.out.println("Total Days: " + total);
            System.out.println("Present   : " + present);
            System.out.println("Absent    : " + (total - present));
            System.out.printf("Percentage: %.2f%%%n", percentage);

        } catch (SQLException e) {
            System.out.println("Error calculating percentage: " + e.getMessage());
        }
    }
}
