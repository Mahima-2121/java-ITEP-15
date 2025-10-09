import java.util.*;

class Student {
    String name;
    int rollNo;
    int age;
    int score;

    public Student(String name, int rollNo, int age, int score) {
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        this.score = score;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo +
                           ", Age: " + age + ", Score: " + score);
    }
}

public class StudentGrouping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[10];

        // Accept 10 students record
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter name, roll no, age, score for student " + (i + 1) + ": ");
            String name = sc.next();
            int rollNo = sc.nextInt();
            int age = sc.nextInt();
            int score = sc.nextInt();
            students[i] = new Student(name, rollNo, age, score);
        }

        // Group students
        System.out.println("\nGroup [0-50]:");
        for (Student s : students) if (s.score >= 0 && s.score < 50) s.display();

        System.out.println("\nGroup [50-65]:");
        for (Student s : students) if (s.score >= 50 && s.score < 65) s.display();

        System.out.println("\nGroup [65-80]:");
        for (Student s : students) if (s.score >= 65 && s.score < 80) s.display();

        System.out.println("\nGroup [80-100]:");
        for (Student s : students) if (s.score >= 80 && s.score <= 100) s.display();
    }
}
