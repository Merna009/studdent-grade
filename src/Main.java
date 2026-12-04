
import java.util.Scanner;


public class Main {

    static Scanner input = new Scanner(System.in);


    public static double readGrade(String subject) {

        double grade;

        do {
            System.out.print("Enter " + subject + " grade: ");
            grade = input.nextDouble();

            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade! Enter a value between 0 and 100.");
            }

        } while (grade < 0 || grade > 100);

        return grade;
    }


    public static boolean isIdUsed(Student[] students, int id, int currentIndex) {

        for (int i = 0; i < currentIndex; i++) {

            if (students[i].getId() == id) {
                return true;
            }
        }

        return false;
    }


    public static Student findStudent(Student[] students, int id) {

        for (int i = 0; i < students.length; i++) {

            if (students[i].getId() == id) {
                return students[i];
            }
        }

        return null;
    }


    public static void displayMenu() {

        System.out.println("\n========== STUDENT GRADE MANAGER ==========");
        System.out.println("1. Display All Students");
        System.out.println("2. Search Student By ID");
        System.out.println("3. Update Student Grades");
        System.out.println("4. Highest Average");
        System.out.println("5. Display Passed Students");
        System.out.println("6. Pass/Fail Totals");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }


    public static void displayAll(Student[] students) {

        System.out.println("Registered Students: " + Student.getStudentCount());

        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    public static void searchStudent(Student[] students) {

        System.out.print("Enter student ID: ");
        int id = input.nextInt();

        Student student = findStudent(students, id);

        if (student != null) {
            student.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }


    public static void updateGrades(Student[] students) {

        System.out.print("Enter student ID: ");
        int id = input.nextInt();

        Student student = findStudent(students, id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Updating grades for " + student.getName());

        double math = readGrade("Math");
        double science = readGrade("Science");

        student.setMathGrade(math);
        student.setScienceGrade(science);

        System.out.println("Grades updated successfully!");
    }


    public static void highestAverage(Student[] students) {

        Student highest = students[0];

        for (int i = 1; i < students.length; i++) {

            if (students[i].getAverage() > highest.getAverage()) {
                highest = students[i];
            }
        }

        System.out.println("Student with the highest average:");
        highest.displayInfo();
    }


    public static void displayPassed(Student[] students) {

        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].getAverage() >= 60) {

                students[i].displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed.");
        }
    }


    public static void passFailTotals(Student[] students) {

        int passed = 0;
        int failed = 0;

        for (int i = 0; i < students.length; i++) {

            if (students[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Passed Students: " + passed);
        System.out.println("Failed Students: " + failed);
    }


    public static void main(String[] args) {

        int numberOfStudents;


        do {
            System.out.print("Enter number of students: ");
            numberOfStudents = input.nextInt();

            if (numberOfStudents <= 0) {
                System.out.println("Number must be positive!");
            }

        } while (numberOfStudents <= 0);


        Student[] students = new Student[numberOfStudents];


        for (int i = 0; i < students.length; i++) {

            System.out.println("\nEnter information for student " + (i + 1));

            int id;

            do {
                System.out.print("Enter student ID: ");
                id = input.nextInt();

                if (isIdUsed(students, id, i)) {
                    System.out.println("This ID already exists! Enter another ID.");
                }

            } while (isIdUsed(students, id, i));

            input.nextLine(); // Clear newline

            System.out.print("Enter student name: ");
            String name = input.nextLine();

            double math = readGrade("Math");
            double science = readGrade("Science");

            students[i] = new Student(id, name, math, science);
        }


        int choice;

        do {

            displayMenu();
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displayAll(students);
                    break;

                case 2:
                    searchStudent(students);
                    break;

                case 3:
                    updateGrades(students);
                    break;

                case 4:
                    highestAverage(students);
                    break;

                case 5:
                    displayPassed(students);
                    break;

                case 6:
                    passFailTotals(students);
                    break;

                case 0:
                    System.out.println("Thank you for using Student Grade Manager!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
