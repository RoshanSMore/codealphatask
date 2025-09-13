package ManageStudentGrades;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

	
	
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== Student Grade Tracker =====");
        
        // Taking student data
        while (true) {
            System.out.print("Enter student name (or type 'exit' to finish): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter grade for " + name + ": ");
            double grade = sc.nextDouble();
            sc.nextLine(); // consume leftover newline

            students.add(new Student(name, grade));
        }

        if (students.isEmpty()) {
            System.out.println("No student data entered.");
            return;
        }


        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;
        String topStudent = "", lowStudent = "";

        for (Student s : students) {
            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
                topStudent = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                lowStudent = s.name;
            }
        }

        double average = total / students.size();

        // Display report
        System.out.println("\n===== Summary Report =====");
        for (Student s : students) {
            System.out.println(s.name + " : " + s.grade);
        }

        System.out.println("--------------------------");
        System.out.println("Average Score : " + average);
        System.out.println("Highest Score : " + highest + " (" + topStudent + ")");
        System.out.println("Lowest Score  : " + lowest + " (" + lowStudent + ")");
    }
}