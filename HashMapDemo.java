package javaadvanced;

import java.util.HashMap;
import java.util.Scanner;

class StudentGrades {
    // HashMap to store student name and grade
    private HashMap<String, Integer> studentMap = new HashMap<>();

    // Method to add a new student
    public void addStudent(String name, int grade) {
        studentMap.put(name, grade);
        System.out.println("Student " + name + " added with grade " + grade);
    }

    // Method to remove a student
    public void removeStudent(String name) {
        if (studentMap.containsKey(name)) {
            studentMap.remove(name);
            System.out.println("Student " + name + " removed.");
        } else {
            System.out.println("Student " + name + " not found.");
        }
    }

    // Method to display student's grade
    public void displayGrade(String name) {
        if (studentMap.containsKey(name)) {
            System.out.println(name + "'s grade: " + studentMap.get(name));
        } else {
            System.out.println("Student " + name + " not found.");
        }
    }

    // Method to display all students
    public void displayAll() {
        System.out.println("All Students:");
        for (String name : studentMap.keySet()) {
            System.out.println(name + " → " + studentMap.get(name));
        }
    }
}

public class HashMapDemo {
    public static void main(String[] args) {
        StudentGrades sg = new StudentGrades();
        Scanner sc = new Scanner(System.in);

        // Sample operations
        sg.addStudent("Ramesh", 85);
        sg.addStudent("Suresh", 90);
        sg.addStudent("Mahesh", 75);

        sg.displayGrade("Suresh");
        sg.removeStudent("Mahesh");
        sg.displayAll();

        sc.close();
    }
}
