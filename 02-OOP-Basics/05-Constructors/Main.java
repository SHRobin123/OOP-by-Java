// =============================================================
// Topic 05: Constructors
// Example: creating student records with three different constructors
//
// Files used: Main.java (this file) + Student.java
//
// How to run (from this folder):
//   java Main.java
//   (Java 22+ finds and compiles Student.java automatically)
// Or in two steps:
//   javac Main.java Student.java   -> creates the .class files
//   java Main                      -> runs the program
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: The parameterized constructor
        // A complete, valid student in ONE line. (In 04-Methods this took four lines.)
        System.out.println("=== STEP 1: new Student(name, id, department, cgpa) ===");
        Student robin = new Student("Sabbir Hossain Robin", "261010159", "EEE", 3.85);

        // STEP 2: The 2-parameter constructor
        // It chains to the 4-parameter constructor with this(...).
        System.out.println();
        System.out.println("=== STEP 2: new Student(name, id) ===");
        Student rahim = new Student("Rahim Uddin", "261010160");

        // STEP 3: The no-arg constructor
        // no-arg -> 2-parameter -> 4-parameter. Watch the order of the messages!
        System.out.println();
        System.out.println("=== STEP 3: new Student() ===");
        Student placeholder = new Student();

        // STEP 4: Every object is ready to use immediately
        System.out.println();
        System.out.println("=== STEP 4: The three students ===");
        robin.showInfo();
        System.out.println();
        rahim.showInfo();
        System.out.println();
        placeholder.showInfo();

        // STEP 5: After creation, methods change the object as usual
        // The constructor runs only ONCE per object, at "new".
        System.out.println();
        System.out.println("=== STEP 5: Updating Rahim after his first semester ===");
        rahim.updateCgpa(3.40);
        rahim.updateCgpa(4.50);           // validation: refused
        rahim.showInfo();
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: new Student(name, id, department, cgpa) ===
 *       [4-parameter constructor] all fields set for Sabbir Hossain Robin
 *
 *     === STEP 2: new Student(name, id) ===
 *       [4-parameter constructor] all fields set for Rahim Uddin
 *       [2-parameter constructor] department and CGPA got starting values
 *
 *     === STEP 3: new Student() ===
 *       [4-parameter constructor] all fields set for Unknown
 *       [2-parameter constructor] department and CGPA got starting values
 *       [no-arg constructor] placeholder record created
 *
 *     === STEP 4: The three students ===
 *     Name       : Sabbir Hossain Robin
 *     ID         : 261010159
 *     Department : EEE
 *     CGPA       : 3.85
 *
 *     Name       : Rahim Uddin
 *     ID         : 261010160
 *     Department : CSE
 *     CGPA       : 0.0
 *
 *     Name       : Unknown
 *     ID         : 000000000
 *     Department : CSE
 *     CGPA       : 0.0
 *
 *     === STEP 5: Updating Rahim after his first semester ===
 *     Rahim Uddin's CGPA is now 3.4
 *     Refused: 4.5 is not a valid CGPA (0.0 to 4.0).
 *     Name       : Rahim Uddin
 *     ID         : 261010160
 *     Department : CSE
 *     CGPA       : 3.4
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A constructor runs AUTOMATICALLY at "new". In STEP 1 to 3, Main
 *     only creates objects and calls no Student method, yet the
 *     "[... constructor]" lines appear: they come from the println()
 *     lines INSIDE the Student constructors. (Those lines are only
 *     there so you can see which constructor runs.)
 *     বাংলায়: new লিখলেই কনস্ট্রাক্টর নিজে থেকে চলে। STEP 1 থেকে 3-এ
 *     Main শুধু অবজেক্ট তৈরি করেছে, Student-এর কোনো মেথড কল করেনি, তবু
 *     "[... constructor]" লাইনগুলো ছাপা হয়েছে; এগুলো আসে কনস্ট্রাক্টরের
 *     ভেতরের println() থেকে।
 *
 *  2. Java picks the constructor by the NUMBER and TYPES of arguments
 *     (constructor overloading): 4 values -> the 4-parameter one,
 *     2 values -> the 2-parameter one, nothing -> the no-arg one.
 *     বাংলায়: কতগুলো আর কোন টাইপের মান দেওয়া হলো, তা দেখে Java ঠিক
 *     করে কোন কনস্ট্রাক্টর চলবে (constructor overloading)।
 *
 *  3. EXAM POINT, the order in STEP 3: we call the no-arg constructor,
 *     but the 4-parameter message comes FIRST. this(...) jumps to the
 *     other constructor at once; that one must FINISH before the rest
 *     of the caller runs. The calls go no-arg -> 2-param -> 4-param,
 *     so the messages come out in REVERSE: 4-param, 2-param, no-arg.
 *     বাংলায়: পরীক্ষার জন্য জরুরি: STEP 3-এ no-arg কনস্ট্রাক্টর কল
 *     করলেও আগে 4-parameter-এর মেসেজ আসে। this(...) সঙ্গে সঙ্গে অন্য
 *     কনস্ট্রাক্টরে চলে যায়, সেটা শেষ হলে তবেই বাকি অংশ চলে। তাই কলের
 *     ক্রম no-arg -> 2 -> 4, কিন্তু মেসেজ আসে উল্টো ক্রমে:
 *     4 -> 2 -> no-arg।
 *
 *  4. Where the values come from: Robin gave all four values (EEE,
 *     3.85). Rahim gave only name and ID, so the 2-parameter
 *     constructor added "CSE" and 0.0. The placeholder got "Unknown"
 *     and "000000000" from the no-arg one, then "CSE" and 0.0. The ID
 *     keeps its zeros because it is a String; an int would drop them.
 *     বাংলায়: Robin চারটা মানই দিয়েছে। Rahim শুধু নাম আর ID দিয়েছে,
 *     তাই "CSE" আর 0.0 এসেছে 2-parameter কনস্ট্রাক্টর থেকে। ID
 *     "000000000" String, তাই শূন্যগুলো থাকে; int হলে মুছে যেত।
 *
 *  5. The constructor runs only ONCE per object, at "new". Later
 *     changes need methods: updateCgpa(3.40) prints "3.4" (a double
 *     drops the extra zero), and updateCgpa(4.50) is refused (shown
 *     as 4.5) because it is above 4.0. The final CGPA is 3.4.
 *     বাংলায়: কনস্ট্রাক্টর প্রতিটি অবজেক্টের জন্য একবারই চলে। পরে
 *     কিছু বদলাতে মেথড লাগে। 3.40 ছাপা হয় 3.4; 4.50 গ্রহণ করা হয় না,
 *     কারণ তা 4.0-এর বেশি।
 *
 *  6. Main.java is the MAIN CLASS: the only file here with main(), so
 *     run "java Main.java". Student.java is the model class; running
 *     it gives:
 *         error: can't find main(String[]) or main() method in class: Student
 *     বাংলায়: Main.java-তেই main() আছে, তাই এটাই রান করতে হবে।
 *     Student.java model class, সেটা রান করলে ওপরের error আসে।
 */
