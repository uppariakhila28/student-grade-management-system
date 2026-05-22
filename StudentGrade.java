import java.util.Scanner;

class Student {
    String name;
    int m1, m2, m3;

    Student(String name, int m1, int m2, int m3) {
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    double calculateAverage() {
        return (m1 + m2 + m3) / 3.0;
    }

    String getGrade() {
        double avg = calculateAverage();

        if (avg >= 75) {
            return "A";
        } else if (avg >= 60) {
            return "B";
        } else if (avg >= 40) {
            return "C";
        } else {
            return "Fail";
        }
    }

    void displayReport() {
        System.out.println("\n----- STUDENT REPORT -----");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3);
        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + getGrade());
    }
}

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter subject 1 marks: ");
        int m1 = sc.nextInt();

        System.out.print("Enter subject 2 marks: ");
        int m2 = sc.nextInt();

        System.out.print("Enter subject 3 marks: ");
        int m3 = sc.nextInt();

        Student s = new Student(name, m1, m2, m3);
        s.displayReport();

        sc.close();
    }
}