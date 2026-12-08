package Connection;

import Homewor2.Student;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Ali", 101, 75);
        Student student2 = new Student("Sara", 102, 45);

        System.out.println("Student 1:");
        student1.displayInfo();
        System.out.println();

        System.out.println("Student 2:");
        student2.displayInfo();
        System.out.println();

        student2.updateGrade(65);
        System.out.println("After updating Sara's grade:");
        student2.displayInfo();
        System.out.println();

        System.out.println(student1.getName() + ": " + (student1.isPassed() ? "Passed" : "Failed"));
        System.out.println(student2.getName() + ": " + (student2.isPassed() ? "Passed" : "Failed"));
        System.out.println();

        System.out.println(student1.getName() + " letter: " + student1.getGradeLetter());
        System.out.println(student2.getName() + " letter: " + student2.getGradeLetter());
    }
}