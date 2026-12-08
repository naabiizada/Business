package Homewor2;

public class Student {


        private String name;
        private int studentId;
        private int grade;

        public Student(String name, int studentId, int grade) {
            this.name = name;
            this.studentId = studentId;
            this.grade = grade;
        }

        public void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("ID: " + studentId);
            System.out.println("Grade: " + grade);
        }


        public void updateGrade(int newGrade) {
            this.grade = newGrade;
        }


        public boolean isPassed() {
            return grade >= 50;
        }

        public String getGradeLetter() {
            if (grade >= 90) return "A";
            else if (grade >= 80) return "B";
            else if (grade >= 70) return "C";
            else if (grade >= 60) return "D";
            else return "F";
        }

        public String getName() {
            return name;
        }
    }

