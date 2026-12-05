// =============================================================
// Project 02 · Student Management System
// Student.java: a Person who has a student ID, a department and courses
// =============================================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends Person {

    public static final int ID_LENGTH = 9;   // e.g. "261010159"

    private final String studentId;      // never changes after admission
    private final String department;     // stored in upper case, e.g. "CSE"
    private final List<Enrollment> enrollments = new ArrayList<>();

    public Student(String studentId, String name, String email, String department) {
        super(name, email);                          // Person checks the name and e-mail
        this.studentId = validateId(studentId);
        this.department = validateDepartment(department);
    }

    // Overrides the abstract method from Person
    @Override
    public String getRole() {
        return "Student";
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    // A read-only VIEW of the list: callers can read it but cannot add or remove items.
    // (Returning the real list would let any class change our data behind our back.)
    public List<Enrollment> getEnrollments() {
        return Collections.unmodifiableList(enrollments);
    }

    // Enrols the student in a course with the marks they got
    public Enrollment enroll(Course course, int marks) {
        Enrollment enrollment = new Enrollment(course, marks);
        addEnrollment(enrollment);
        return enrollment;
    }

    // Adds a ready-made Enrollment (it also accepts subclasses of Enrollment)
    public void addEnrollment(Enrollment enrollment) {
        if (enrollment == null) {
            throw new IllegalArgumentException("Enrollment cannot be null.");
        }
        String code = enrollment.getCourse().getCode();
        if (findEnrollment(code) != null) {
            throw new IllegalArgumentException(getName() + " is already enrolled in " + code + ".");
        }
        enrollments.add(enrollment);
    }

    // Changes the marks of one course, e.g. after an exam script is re-checked
    public void updateMarks(String courseCode, int newMarks) {
        Enrollment enrollment = findEnrollment(courseCode);
        if (enrollment == null) {
            throw new IllegalArgumentException(getName() + " is not enrolled in " + courseCode + ".");
        }
        enrollment.setMarks(newMarks);
    }

    public int getCourseCount() {
        return enrollments.size();
    }

    // Stream: turn each enrollment into its credits, then add them up
    public double getTotalCredits() {
        return enrollments.stream()
                .mapToDouble(e -> e.getCourse().getCredits())
                .sum();
    }

    // CGPA = sum of (grade point x credits) / sum of credits, rounded to 2 decimals.
    // Calculated every time from the marks, so it is never out of date.
    public double calculateCgpa() {
        double totalCredits = getTotalCredits();
        if (totalCredits == 0) {
            return 0.0;                      // no courses yet: avoid dividing by zero
        }
        double totalPoints = 0;
        for (Enrollment e : enrollments) {
            totalPoints += e.getGradePoint() * e.getCourse().getCredits();
        }
        double cgpa = totalPoints / totalCredits;
        return Math.round(cgpa * 100) / 100.0;   // 3.7857... -> 3.79
    }

    // true if at least one course has an F
    public boolean hasFailedCourse() {
        return enrollments.stream().anyMatch(e -> !e.isPassed());
    }

    // Builds a multi-line transcript as one String (the caller decides where to print it)
    public String getTranscript() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript of ").append(getName())
          .append(" (ID ").append(studentId).append(", ").append(department).append(")\n");
        if (enrollments.isEmpty()) {
            sb.append("  No courses yet.");
            return sb.toString();
        }
        sb.append(String.format("%-6s  %-28s  %4s  %5s  %-2s  %4s%n",
                "Code", "Course", "Cr.", "Marks", "Gr", "GP"));
        for (Enrollment e : enrollments) {
            sb.append(e).append("\n");          // uses Enrollment.toString()
        }
        sb.append(String.format("Credits: %.1f   CGPA: %.2f", getTotalCredits(), calculateCgpa()));
        if (hasFailedCourse()) {
            sb.append("   (has an F: must retake)");
        }
        return sb.toString();
    }

    // Finds the enrollment for a course code, or returns null if there is none
    private Enrollment findEnrollment(String courseCode) {
        if (courseCode == null) {
            return null;
        }
        for (Enrollment e : enrollments) {
            if (e.getCourse().getCode().equalsIgnoreCase(courseCode.trim())) {
                return e;
            }
        }
        return null;
    }

    // A student ID must be exactly 9 digits
    private static String validateId(String studentId) {
        if (studentId == null) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        String id = studentId.trim();
        if (id.length() != ID_LENGTH) {
            throw new IllegalArgumentException("Student ID must have exactly " + ID_LENGTH + " digits: " + studentId);
        }
        for (int i = 0; i < id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                throw new IllegalArgumentException("Student ID can only contain digits: " + studentId);
            }
        }
        return id;
    }

    private static String validateDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        return department.trim().toUpperCase();    // "cse " -> "CSE"
    }

    @Override
    public String toString() {
        // e.g. 261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
        return String.format("%-9s  %-22s  %-4s  %4.1f cr  CGPA %.2f",
                studentId, getName(), department, getTotalCredits(), calculateCgpa());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Student.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Student
 *
 *  That is NOT a bug. Student is a blueprint: it has no main() method,
 *  and Java can only START a program from a main() method. Run one of
 *  the files that USE Student instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট; এতে main() নেই,
 *  আর Java প্রোগ্রাম শুরু করতে পারে শুধু main() থেকে। তাই
 *  java Main.java অথবা java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Student prints NOTHING itself. getTranscript() RETURNS one String,
 *  and Main prints it (section 5):
 *     Transcript of Sabbir Hossain Robin (ID 261010159, CSE)
 *     Code    Course                         Cr.  Marks  Gr    GP
 *     CSE101  Structured Programming         3.0     85  A+  4.00
 *     CSE102  Structured Programming Lab     1.5     92  A+  4.00
 *     MAT101  Differential Calculus          3.0     78  A   3.75
 *     PHY101  Physics I                      3.0     74  A-  3.50
 *     Credits: 10.5   CGPA: 3.79
 *  toString() gives one list row (section 7):
 *        261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
 *  calculateCgpa() and hasFailedCourse() before and after
 *  updateMarks("PHY101", 41) (section 6):
 *     Before: Rahim Uddin has CGPA 2.29, failed a course: true
 *     After : Rahim Uddin has CGPA 2.86, failed a course: false
 *  enroll() and the constructor throw (section 10):
 *     [ERROR] Sabbir Hossain Robin is already enrolled in CSE101.
 *     [ERROR] Student ID can only contain digits: 26101O200
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. CGPA = sum of (grade point x credits) / total credits, rounded:
 *     Robin (4.00x3 + 4.00x1.5 + 3.75x3 + 3.50x3) / 10.5 = 3.7857...
 *     -> Math.round(378.57...) / 100.0 = 3.79.
 *     বাংলায়: CGPA = (গ্রেড পয়েন্ট x ক্রেডিট)-এর যোগফল / মোট ক্রেডিট,
 *     তারপর দুই দশমিকে রাউন্ড: 3.7857... হয় 3.79।
 *
 *  2. Rahim: (3.25x3 + 4.00x1.5 + 2.75x3 + 0.00x3) / 10.5 = 24 / 10.5
 *     = 2.29. After the re-check, PHY101 is a D (2.00): 30 / 10.5 = 2.86,
 *     and he no longer has an F. The CGPA is calculated every time, so
 *     nothing else had to change.
 *     বাংলায়: পুনর্মূল্যায়নে F থেকে D হওয়ায় CGPA 2.29 থেকে 2.86 হয়;
 *     CGPA প্রতিবার নম্বর থেকে হিসাব হয়, তাই আর কিছু বদলাতে হয়নি।
 *
 *  3. With no courses, calculateCgpa() returns 0.0 instead of dividing
 *     by zero. That is why Rahim shows "0.0 cr  CGPA 0.00" in section 3.
 *     বাংলায়: কোনো কোর্স না থাকলে শূন্য দিয়ে ভাগ না করে 0.0 ফেরত দেয়,
 *     তাই সেকশন ৩-এ "CGPA 0.00"।
 *
 *  4. getEnrollments() returns a read-only view, so clear() throws
 *     UnsupportedOperationException (section 10) and Robin still has
 *     4 courses.
 *     বাংলায়: getEnrollments() শুধু পড়ার জন্য; clear() করতে গেলে
 *     exception হয়, কোর্সগুলো ঠিক থাকে।
 */
