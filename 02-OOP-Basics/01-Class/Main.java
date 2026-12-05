// =============================================================
// Topic 01: Class
// Example: a Student class (in Student.java) used by a Main class
//
// How to run (from this folder):
//   java Main.java
// Java 22+ compiles Student.java automatically too, because
// Main uses the Student class.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Use the Student blueprint to create two students.
        // "new Student(...)" builds one student; the values in the
        // brackets are handed to the constructor.
        // (You'll study objects properly in the next topic: 02-Object.)
        Student robin = new Student("Sabbir Hossain Robin", "261010159", "CSE", 3.85);
        Student rafi = new Student("Rafi Ahmed", "261010126", "CSE", 3.40);

        // STEP 2: Ask each student to show its own data.
        // The SAME method prints DIFFERENT values, because each
        // student has its own name, id, department and cgpa.
        System.out.println("=== Student 1 ===");
        robin.showInfo();

        System.out.println();
        System.out.println("=== Student 2 ===");
        rafi.showInfo();

        // STEP 3: Call the other methods (the behaviour).
        System.out.println();
        System.out.println("=== What they do ===");
        robin.study();
        rafi.study();
        robin.checkScholarship();
        rafi.checkScholarship();

        // STEP 4: Change one field of ONE student.
        // Only rafi's cgpa changes; robin is not affected.
        rafi.cgpa = 3.80;

        System.out.println();
        System.out.println("=== After Rafi's new result ===");
        rafi.checkScholarship();
        System.out.println("Robin's CGPA is still " + robin.cgpa);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Student 1 ===
 *     Name       : Sabbir Hossain Robin
 *     ID         : 261010159
 *     Department : CSE
 *     CGPA       : 3.85
 *
 *     === Student 2 ===
 *     Name       : Rafi Ahmed
 *     ID         : 261010126
 *     Department : CSE
 *     CGPA       : 3.4
 *
 *     === What they do ===
 *     Sabbir Hossain Robin is studying Java OOP.
 *     Rafi Ahmed is studying Java OOP.
 *     Sabbir Hossain Robin gets a merit scholarship.
 *     Rafi Ahmed needs a CGPA of 3.75 for a scholarship.
 *
 *     === After Rafi's new result ===
 *     Rafi Ahmed gets a merit scholarship.
 *     Robin's CGPA is still 3.85
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Only a file with a main() method can be run. Main.java has main(),
 *     so the program starts here. Student.java has NO main(), so
 *     "java Student.java" fails with:
 *         error: can't find main(String[]) or main() method in class: Student
 *     "java Main.java" works, and Java compiles Student.java for you
 *     because Main uses the Student class.
 *     বাংলায়: শুধু main() মেথড থাকা ফাইলই রান করা যায়। Main.java-তে
 *     main() আছে, তাই প্রোগ্রাম এখান থেকেই শুরু হয়। Student.java-তে
 *     main() নেই, তাই সেটা সরাসরি রান করলে ওপরের error আসে।
 *     "java Main.java" চালালে Java নিজেই Student.java কম্পাইল করে নেয়।
 *
 *  2. Rafi's CGPA is written as 3.40 but prints as "3.4". A double does
 *     not remember extra zeros at the end, so println shows 3.4.
 *     বাংলায়: double শেষের বাড়তি শূন্য মনে রাখে না, তাই 3.40 লিখলেও
 *     ছাপা হয় 3.4।
 *
 *  3. The SAME method prints DIFFERENT values. robin.showInfo() and
 *     rafi.showInfo() run the same code, but each one uses its OWN
 *     fields (name, id, department, cgpa).
 *     বাংলায়: একই মেথড, কিন্তু আলাদা অবজেক্টে কল করলে প্রত্যেকে
 *     নিজের ফিল্ডের মান ব্যবহার করে, তাই আউটপুট আলাদা হয়।
 *
 *  4. "rafi.cgpa = 3.80;" changes ONLY Rafi. That is why Rafi now gets
 *     the scholarship, while Robin's CGPA is still 3.85.
 *     বাংলায়: শুধু rafi-র cgpa বদলেছে; robin-এর ওপর কোনো প্রভাব নেই।
 *
 *  5. System.out.println() with nothing inside prints an empty line.
 *     That is where the blank lines between the sections come from.
 *     বাংলায়: ভেতরে কিছু ছাড়া println() একটা ফাঁকা লাইন ছাপে, তাই
 *     সেকশনগুলোর মাঝে ফাঁকা লাইন দেখা যায়।
 */
