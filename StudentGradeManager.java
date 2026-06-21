import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeManager {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        loadStudents();
        runMenu();
    }

    // Loads 10 students
    private static void loadStudents() {
        students.add(new Student("Ali Haider", new int[] { 33, 36, 30 }));
        students.add(new Student("Amir", new int[] { 91, 88, 94 }));
        students.add(new Student("Sam", new int[] { 78, 82, 75 }));
        students.add(new Student("Usman", new int[] { 52, 48, 55 }));
        students.add(new Student("Alaqmar", new int[] { 39, 44, 41 }));
        students.add(new Student("M Ali", new int[] { 99, 98, 100 }));
        students.add(new Student("Yamuna", new int[] { 71, 69, 74 }));
        students.add(new Student("Ahmad", new int[] { 58, 61, 63 }));
        students.add(new Student("Mulualam", new int[] { 98, 100, 100 }));
        students.add(new Student("Aminat", new int[] { 100, 99, 100 }));
    }

    private static void runMenu() {
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = readIntInRange("Choose an option: ", 1, 9);

            switch (choice) {
                case 1:
                    displayStudents();
                    break;
                case 2:
                    addStudent();
                    break;
                case 3:
                    removeStudent();
                    break;
                case 4:
                    displayClassAverage();
                    break;
                case 5:
                    showHighestAndLowestPerformer();
                    break;
                case 6:
                    displayPassFailSummary();
                    break;
                case 7:
                    displayPassedStudents();
                    break;
                case 8:
                    displayFailedStudents();
                case 9:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");

            }
        }
    }

    private static void displayMenu() {
        System.out.println();
        System.out.println("STUDENT GRADE MANAGER");
        System.out.println();
        System.out.println("1. Display all students");
        System.out.println("2. Add a student");
        System.out.println("3. Remove a student");
        System.out.println("4. Display class average");
        System.out.println("5. Show highest and lowest performer");
        System.out.println("6. Show grade summaries");
        System.out.println("7. View passed students");
        System.out.println("8. View failed students");
        System.out.println("9. Exit");
        System.out.println();
    }

    private static void displayStudents() {
        System.out.println();
        System.out.printf("%-20s %-10s %-10s %-10s %-10s %-10s %-30s%n",
                "Name", "Mark 1", "Mark 2", "Mark 3", "Average", "Grade", "Comment");
        System.out.println();

        for (Student student : students) {
            printStudentRow(student);
        }
        System.out.println();
    }

    private static void printStudentRow(Student student) {
        int[] marks = student.getMarks();
        System.out.printf("%-20s %-10d %-10d %-10d %-10.2f %-10s %-30s%n",
                student.getName(),
                marks[0], marks[1], marks[2],
                student.getAverage(),
                student.getGrade(),
                student.getPerformanceComment());
    }

    private static void addStudent() {
        String name = readNonEmptyText("Enter student name: ");
        int[] marks = new int[3];

        for (int i = 0; i < 3; i++) {
            marks[i] = readIntInRange("Enter mark for assignment " + (i + 1) + " (0-100): ", 0, 100);
        }

        students.add(new Student(name, marks));
        System.out.println("Student added successfully.");
    }

    private static void removeStudent() {
        if (students.isEmpty()) {
            System.out.println("There are no students to remove.");
        }

        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int choice = readIntInRange("Enter the number of the student to remove: ", 1, students.size());
        Student removedStudent = students.remove(choice - 1);
        System.out.println(removedStudent.getName() + " has been removed.");
    }

    // Takes average of each student's average to get class average
    private static void displayClassAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records are available.");
            return;
        }

        double total = 0;
        for (Student student : students) {
            total += student.getAverage();
        }

        double classAverage = total / students.size();
        System.out.printf("\nClass average mark: %.2f%n", classAverage);
    }

    private static void showHighestAndLowestPerformer() {
        if (students.isEmpty()) {
            System.out.println("No student records are available.");
            return;
        }

        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student student : students) {
            if (student.getAverage() > highest.getAverage()) {
                highest = student;
            }
            if (student.getAverage() < lowest.getAverage()) {
                lowest = student;
            }
        }

        System.out.println("\nHIGHEST PERFORMING STUDENT");
        System.out.printf("%s with an average of %.2f (%s)%n",
                highest.getName(), highest.getAverage(), highest.getGrade());

        System.out.println("\nLOWEST PERFORMING STUDENT");
        System.out.printf("%s with an average of %.2f (%s)%n",
                lowest.getName(), lowest.getAverage(), lowest.getGrade());
    }

    private static void displayPassFailSummary() {
        int passed = 0;
        int failed = 0;

        for (Student student : students) {
            if (student.hasPassed()) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("\nPASS/FAIL SUMMARY");
        System.out.println();
        System.out.println("Students passed: " + passed);
        System.out.println("Students failed: " + failed);
        System.out.println();
    }

    private static void displayPassedStudents() {
        displayFilteredStudents(true);
    }

    private static void displayFailedStudents() {
        displayFilteredStudents(false);
    }

    private static void displayFilteredStudents(boolean passedOnly) {
        System.out.println(passedOnly ? "\nPASSED STUDENTS" : "\nFAILED STUDENTS");
        System.out.println();
        System.out.printf("%-20s %-10s %-10s %-10s %-10s %-10s %-30s%n",
                "Name", "Mark 1", "Mark 2", "Mark 3", "Average", "Grade", "Comment");
        System.out.println();

        boolean found = false;
        for (Student student : students) {
            if (student.hasPassed() == passedOnly) {
                printStudentRow(student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching students found.");
        }

        System.out.println();
    }

    private static String readNonEmptyText(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty.");
        }

    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();

            try {
                int num = Integer.parseInt(input);

                if (num >= min && num <= max) {
                    return num;
                }

                System.out.printf("Please enter a number between %d and %d%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid Number");
            }
        }
    }
}
