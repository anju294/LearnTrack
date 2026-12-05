
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;

import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n===== LEARNTRACK =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        studentMenu();
                        break;
                    case 2:
                        courseMenu();
                        break;
                    case 3:
                        enrollmentMenu();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using LearnTrack!");
                        break;
                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        scanner.close();
    }

    private static void studentMenu() {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Deactivate Student");
            System.out.println("5. Update Student");
            System.out.println("0. Back");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("First name: ");
                        String first = scanner.nextLine();

                        System.out.print("Last name: ");
                        String last = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Batch: ");
                        String batch = scanner.nextLine();

                        studentService.addStudent(first, last, email, batch);
                        break;

                    case 2:
                        for (Student s : studentService.listStudents()) {
                            System.out.println(s);
                        }
                        break;

                    case 3:
                        System.out.print("Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.println(studentService.findStudentById(id));
                        break;

                    case 4:
                        System.out.print("Student ID: ");
                        int deactivateId = Integer.parseInt(scanner.nextLine());

                        studentService.removeStudent(deactivateId);
                        break;

                    case 5:
                        System.out.print("Student ID: ");
                        int updateId = Integer.parseInt(scanner.nextLine());

                        System.out.print("First name: ");
                        String newFirst = scanner.nextLine();

                        System.out.print("Last name: ");
                        String newLast = scanner.nextLine();

                        System.out.print("Email: ");
                        String newEmail = scanner.nextLine();

                        System.out.print("Batch: ");
                        String newBatch = scanner.nextLine();

                        studentService.updateStudent(
                                updateId, newFirst, newLast, newEmail, newBatch
                        );
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void courseMenu() {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- COURSE MANAGEMENT ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate Course");
            System.out.println("4. Deactivate Course");
            System.out.println("0. Back");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Course name: ");
                        String name = scanner.nextLine();

                        System.out.print("Description: ");
                        String description = scanner.nextLine();

                        System.out.print("Duration in weeks: ");
                        int duration = Integer.parseInt(scanner.nextLine());

                        courseService.addCourse(name, description, duration);
                        break;

                    case 2:
                        for (Course c : courseService.listCourses()) {
                            System.out.println(c);
                        }
                        break;

                    case 3:
                    case 4:
                        System.out.print("Course ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        courseService.updateCourseStatus(id, choice == 3);
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (EntityNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void enrollmentMenu() {

        boolean back = false;

        while (!back) {
            System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
            System.out.println("1. Enroll Student");
            System.out.println("2. View Student Enrollments");
            System.out.println("3. Complete Enrollment");
            System.out.println("4. Cancel Enrollment");
            System.out.println("0. Back");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Student ID: ");
                        int studentId = Integer.parseInt(scanner.nextLine());

                        System.out.print("Course ID: ");
                        int courseId = Integer.parseInt(scanner.nextLine());

                        enrollmentService.enrollStudent(studentId, courseId);
                        break;

                    case 2:
                        System.out.print("Student ID: ");
                        int searchId = Integer.parseInt(scanner.nextLine());

                        ArrayList<Enrollment> enrollments =
                                enrollmentService.getEnrollmentsByStudent(searchId);

                        if (enrollments.isEmpty()) {
                            System.out.println("No enrollments found.");
                        } else {
                            for (Enrollment e : enrollments) {
                                System.out.println(e);
                            }
                        }
                        break;

                    case 3:
                    case 4:
                        System.out.print("Enrollment ID: ");
                        int enrollmentId = Integer.parseInt(scanner.nextLine());

                        String status = choice == 3 ? "COMPLETED" : "CANCELLED";

                        enrollmentService.updateEnrollmentStatus(
                                enrollmentId, status
                        );
                        break;

                    case 0:
                        back = true;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (EntityNotFoundException | IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
