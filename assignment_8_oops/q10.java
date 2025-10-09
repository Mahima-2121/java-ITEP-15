import java.util.ArrayList;
class Student {
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // Constructor
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Method to add a course
    public void addCourse(String course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println(course + " added for " + name);
        } else {
            System.out.println(course + " is already registered.");
        }
    }

    // Method to remove a course
    public void removeCourse(String course) {
        if (courses.contains(course)) {
            courses.remove(course);
            System.out.println(course + " removed for " + name);
        } else {
            System.out.println(course + " not found.");
        }
    }

    // Display student details
    public void displayStudent() {
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", "A");
        
        s1.addCourse("Math");
        s1.addCourse("Science");
        s1.addCourse("English");
        
        s1.displayStudent();

        s1.removeCourse("Science");
        s1.displayStudent();
    }
}