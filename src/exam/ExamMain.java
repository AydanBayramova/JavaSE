package exam;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExamMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();

        while (true) {
            System.out.println("\n====== STUDENT TASK MANAGER ======");
            System.out.println("1. Add student");
            System.out.println("2. Add exam to student");
            System.out.println("3. Show all students");
            System.out.println("4.  Show pass/fail status");
            System.out.println("5. Show top student");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Enter name:");
                    String name = sc.nextLine();
                    studentService.addStudent(new Student(name));
                    break;

                case 2:
                    System.out.println("Enter student id:");
                    int id = sc.nextInt();
                    Student student = studentService.findStudentById(id);
                    if (student != null) {
                        System.out.print("Enter subject: ");
                        String subject = sc.nextLine();
                        System.out.print("Enter score: ");
                        int score = sc.nextInt();
                        sc.nextLine();
                        student.addExam(new Exam(subject, score));
                        System.out.println("Exam added.");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    for (Student student1 : studentService.arrayList) {
                        System.out.println(student1);
                    }
                    break;

                case 4:
                    studentService.printStudentsWithStatus();
                    break;

                case 5:
                    studentService.findTopStudent();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

}
