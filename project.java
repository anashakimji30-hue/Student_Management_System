import java.util.Scanner;

class AttendanceManager {
    private int[] studentIds;
    private String[] studentNames;
    private int[][] attendance;
    private int studentCount;
    private int totalDays;

    public AttendanceManager(int maxStudents, int totalDays) {
        this.studentIds = new int[maxStudents];
        this.studentNames = new String[maxStudents];
        this.attendance = new int[maxStudents][totalDays];
        this.studentCount = 0;
        this.totalDays = totalDays;
    }

    public void addStudent(int id, String name, int days) {
        studentIds[studentCount] = id;
        studentNames[studentCount] = name;
        studentCount++;
        System.out.println("Student added successfully.");
    }

    public void markAttendance(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == id) {
                Scanner sc = new Scanner(System.in);
                for (int d = 0; d < totalDays; d++) {
                    System.out.print("Day " + (d + 1) + " (1 = Present, 0 = Absent): ");
                    attendance[i][d] = sc.nextInt();
                }
                System.out.println("Attendance marked.");
                return;
            }
        }
        System.out.println("Student ID not found.");
    }

    public void viewAttendance(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == id) {
                System.out.println("Attendance for " + studentNames[i] + ":");
                for (int d = 0; d < totalDays; d++) {
                    System.out.println("Day " + (d + 1) + ": " +
                            (attendance[i][d] == 1 ? "Present" : "Absent"));
                }
                return;
            }
        }
        System.out.println("Student ID not found.");
    }

    public void generateReport() {
        System.out.println("\nAttendance Report:");
        for (int i = 0; i < studentCount; i++) {
            int present = 0;
            for (int d = 0; d < totalDays; d++) {
                present += attendance[i][d];
            }
            System.out.println(studentNames[i] + " (" + studentIds[i] + ") - Present: "
                    + present + "/" + totalDays);
        }
    }
}

public class project {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int students = sc.nextInt();

        System.out.print("Enter total number of days: ");
        int days = sc.nextInt();
        sc.nextLine();

        AttendanceManager manager = new AttendanceManager(students, days);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add new student");
            System.out.println("2. Mark attendance for a student");
            System.out.println("3. View attendance for a student");
            System.out.println("4. Generate attendance report");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    manager.addStudent(id, name, days);
                    break;

                case 2:
                    System.out.print("Enter student ID to mark attendance: ");
                    int markId = sc.nextInt();
                    manager.markAttendance(markId);
                    break;

                case 3:
                    System.out.print("Enter student ID to view attendance: ");
                    int viewId = sc.nextInt();
                    manager.viewAttendance(viewId);
                    break;

                case 4:
                    manager.generateReport();
                    break;

                case 5:
                    System.out.println("Exiting the program.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
