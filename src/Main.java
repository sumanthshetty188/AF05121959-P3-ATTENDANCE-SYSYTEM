import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        AttendanceDAO dao = new AttendanceDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("    Welcome to Attendance Management System");
        System.out.println("==========================================");

        boolean running = true;

        while (running) {
            System.out.println("\n---------- MAIN MENU ----------");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Attendance Report");
            System.out.println("5. Calculate Attendance Percentage");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    dao.addStudent(id, name);
                    break;

                case 2:
                    dao.viewAllStudents();
                    break;

                case 3:
                    dao.viewAllStudents();
                    System.out.print("\nEnter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Status (Present/Absent): ");
                    String status = sc.nextLine();
                    dao.markAttendance(sid, status);
                    break;

                case 4:
                    dao.viewAttendanceReport();
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int pid = sc.nextInt();
                    dao.calculateAttendancePercentage(pid);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-6.");
            }
        }

        sc.close();
    }
}
