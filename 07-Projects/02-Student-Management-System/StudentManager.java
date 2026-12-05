// =============================================================
// Project 02 · Student Management System
// StudentManager.java: the service class that keeps all students and
//                      answers questions about them (find, search, sort)
// =============================================================

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentManager {

    // Key = student ID, value = the Student object.
    // LinkedHashMap: fast lookup by ID AND it remembers the order students were added.
    private final Map<String, Student> students = new LinkedHashMap<>();

    // Adds a new student. Two students can never share an ID.
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (students.containsKey(student.getStudentId())) {
            throw new IllegalArgumentException("A student with ID " + student.getStudentId() + " already exists.");
        }
        students.put(student.getStudentId(), student);
    }

    // OVERLOADED version (same name, different parameters):
    // builds the Student from plain values, adds it with the method above, returns it.
    public Student addStudent(String studentId, String name, String email, String department) {
        Student student = new Student(studentId, name, email, department);
        addStudent(student);
        return student;
    }

    // Finds a student by ID. Not found is a normal situation the caller must
    // handle, so we throw a CHECKED exception instead of returning null.
    public Student findById(String studentId) throws StudentNotFoundException {
        String key = (studentId == null) ? "" : studentId.trim();
        Student student = students.get(key);
        if (student == null) {
            throw new StudentNotFoundException(key);
        }
        return student;
    }

    // Case-insensitive, partial match: "ah" finds "Nusrat Jahan", "Rahim Uddin" and "Tanvir Ahmed"
    public List<Student> searchByName(String keyword) {
        String needle = (keyword == null) ? "" : keyword.trim().toLowerCase();
        return students.values().stream()
                .filter(s -> s.getName().toLowerCase().contains(needle))
                .toList();
    }

    public List<Student> filterByDepartment(String department) {
        String wanted = (department == null) ? "" : department.trim();
        return students.values().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(wanted))
                .toList();
    }

    // Merit list: highest CGPA first; if two CGPAs are equal, sort those by name.
    // Method references (Student::calculateCgpa) are short lambdas.
    public List<Student> sortedByCgpa() {
        List<Student> list = new ArrayList<>(students.values());   // copy: our map stays untouched
        list.sort(Comparator.comparingDouble(Student::calculateCgpa)
                .reversed()
                .thenComparing(Student::getName));
        return list;
    }

    // Alphabetical order, ignoring upper/lower case (written as a lambda Comparator)
    public List<Student> sortedByName() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        return list;
    }

    // The best n students (streams: sort, then keep the first n)
    public List<Student> topStudents(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n cannot be negative.");
        }
        return sortedByCgpa().stream().limit(n).toList();
    }

    public List<Student> studentsWithFailedCourses() {
        return students.values().stream()
                .filter(Student::hasFailedCourse)
                .toList();
    }

    // Average of all CGPAs (0.0 if there are no students yet)
    public double averageCgpa() {
        return students.values().stream()
                .mapToDouble(Student::calculateCgpa)
                .average()
                .orElse(0.0);
    }

    // A copy of all students in the order they were added
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public int getStudentCount() {
        return students.size();
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java StudentManager.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: StudentManager
 *
 *  That is NOT a bug. StudentManager is a service class with no main().
 *  Main.java and Practice.java both create one, so run one of them
 *  instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। StudentManager একটা সার্ভিস ক্লাস, এতে
 *  main() নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  StudentManager prints NOTHING itself. It returns lists and numbers,
 *  and Main prints them:
 *
 *  searchByName("AH") returns 3 students (section 8):
 *        261010159  Nusrat Jahan      CSE   10.5 cr  CGPA 3.79
 *        261010160  Rahim Uddin       CSE   10.5 cr  CGPA 2.86
 *        261020011  Tanvir Ahmed      EEE   12.0 cr  CGPA 3.81
 *  topStudents(3) returns the first 3 of sortedByCgpa():
 *        Farhana Akter  3.93
 *        Tanvir Ahmed   3.81
 *        Nusrat Jahan   3.79
 *  averageCgpa() returns 3.228:
 *     Average CGPA: 3.23
 *  findById("261099999") and addStudent(same ID) throw (section 10):
 *     [ERROR] No student found with ID 261099999.
 *     [ERROR] A student with ID 261010159 already exists.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Average: (3.79 + 2.86 + 3.81 + 3.93 + 1.75) / 5 = 16.14 / 5 =
 *     3.228, and "%.2f" prints it as 3.23.
 *     বাংলায়: গড় 3.228, "%.2f" দিয়ে দুই দশমিকে দেখায় 3.23।
 *
 *  2. sortedByCgpa(): highest CGPA first; equal CGPAs are sorted by name
 *     (thenComparing). In Practice's sample run Mehedi and Tanvir both
 *     have 4.00, so Mehedi comes first.
 *     বাংলায়: বেশি CGPA আগে; সমান হলে নামের ক্রমে সাজানো হয়।
 *
 *  3. searchByName() ignores case and matches any part of the name, so
 *     "AH" finds JAHan, RAHim and AHmed, but not Farhana or Sadia.
 *     বাংলায়: সার্চ বড়-ছোট হাতের পার্থক্য দেখে না, নামের যেকোনো অংশ মেলায়।
 *
 *  4. findById() never returns null. A missing ID throws the checked
 *     StudentNotFoundException, so the caller MUST handle it.
 *     বাংলায়: findById() কখনো null দেয় না; না পেলে checked exception
 *     দেয়, তাই caller-কে সেটা সামলাতেই হয়।
 */
