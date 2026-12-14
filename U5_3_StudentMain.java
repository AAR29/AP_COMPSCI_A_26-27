// Change file name to U5_3_StudentMain.java
public class U5_3_StudentMain {
    public static void main(String[] args) {
        // Test 1: Create a Student with name only (all 3 test scores default to 0)
        Student st1 = new Student("Goro", "Akechi");
        System.out.println("--- Goro (Before Setting Scores) ---");
        System.out.println(st1);

        // Set Goro's 3 test scores
        st1.setTestScore(1, 85);
        st1.setTestScore(2, 90);
        st1.setTestScore(3, 94);

        System.out.println("--- Goro (After Setting Scores) ---");
        System.out.println(st1);
        System.out.println("Goro's Course 2 Score: " + st1.getTestScore(2));
        System.out.println("Goro's Average: " + st1.getAverage());

        // Test 2: Create a Student using the overloaded constructor with 3 Course objects
        Course math = new Course(95);
        Course english = new Course(88);
        Course cs = new Course(100);
        Student st2 = new Student("Maya", "Amano", math, english, cs);

        System.out.println("\n--- Second Student ---");
        System.out.println(st2);
        System.out.println("Maya's Course 3 Score: " + st2.getTestScore(3));
    }
}

// Student class - has 3 Course objects
class Student {
    private String firstName, lastName;
    private Course c1, c2, c3;

    // Constructor 1: empty Student object (all scores initialized to 0)
    public Student() {
        firstName = "";
        lastName = "";
        c1 = new Course();
        c2 = new Course();
        c3 = new Course();
    }

    // Constructor 2 (overloaded): Student object with name only (all scores initialized to 0)
    public Student(String first, String last) {
        firstName = first;
        lastName = last;
        c1 = new Course();
        c2 = new Course();
        c3 = new Course();
    }

    // Constructor 3 (overloaded): Student object with name and 3 Course objects
    public Student(String first, String last, Course course1, Course course2, Course course3) {
        firstName = first;
        lastName = last;
        c1 = course1;
        c2 = course2;
        c3 = course3;
    }

    // Setter: sets the test score for course 1, 2, or 3
    public void setTestScore(int courseNum, int score) {
        Course target = getCourse(courseNum);
        if (target != null) {
            target.setScore(score);
        }
    }

    // Getter: returns the test score for course 1, 2, or 3 (-1 if invalid course number)
    public int getTestScore(int courseNum) {
        Course target = getCourse(courseNum);
        if (target != null) {
            return target.getScore();
        }
        return -1;
    }

    // Computes and returns the average of all 3 test scores
    public double getAverage() {
        return (c1.getScore() + c2.getScore() + c3.getScore()) / 3.0;
    }

    // Private helper method: returns the matching Course object
    private Course getCourse(int courseNum) {
        if (courseNum == 1) {
            return c1;
        } else if (courseNum == 2) {
            return c2;
        } else if (courseNum == 3) {
            return c3;
        }
        return null;
    }

    // Returns a formatted summary of the student's details
    public String toString() {
        String result = firstName + " " + lastName + "\n";
        result += "Course 1 Score: " + c1.getScore() + "\n";
        result += "Course 2 Score: " + c2.getScore() + "\n";
        result += "Course 3 Score: " + c3.getScore() + "\n";
        result += "Average Score: " + getAverage() + "\n";
        return result;
    }
}

// Course class - holds a single test score
class Course {
    private int score;

    // Constructor 1: default constructor initializes score to 0
    public Course() {
        score = 0;
    }

    // Constructor 2 (overloaded): initializes score to a given value if valid
    public Course(int inScore) {
        if (isValidScore(inScore)) {
            score = inScore;
        } else {
            score = 0;
        }
    }

    // Setter: updates score if valid
    public void setScore(int inScore) {
        if (isValidScore(inScore)) {
            score = inScore;
        }
    }

    // Getter: returns current score
    public int getScore() {
        return score;
    }

    // Private helper method: verifies score is between 0 and 100
    private boolean isValidScore(int inScore) {
        return inScore >= 0 && inScore <= 100;
    }
}