// =============================================================
// Topic 07: Methods
// Example: student report cards built from small methods
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

public class Main {

    // main is a method too: the one the JVM calls first.
    public static void main(String[] args) {

        // STEP 1: Call a void method with no parameters
        printLine();
        System.out.println("     STUDENT REPORT CARDS");
        printLine();

        // STEP 2: Call methods that RETURN a value, and store the results
        int total = calculateTotal(78, 85, 92);        // arguments: 78, 85, 92
        double average = calculateAverage(total, 3);
        String grade = gradeFromMarks(average);

        System.out.println("Quick check -> total: " + total
                + ", average: " + average + ", grade: " + grade);
        printLine();

        // STEP 3: One method that calls other methods
        // Three report cards, three lines: no copy-pasted calculations.
        printReport("Rahim", 78, 85, 92);
        printReport("Karim", 72, 68, 76);
        printReport("Nusrat", 35, 42, 31);

        // STEP 4: Pass-by-value -> a method receives a COPY of the argument
        int nusratMark = 38;
        tryToAddGrace(nusratMark);                     // changes only the method's copy
        System.out.println("After tryToAddGrace : " + nusratMark);   // still 38

        nusratMark = addGrace(nusratMark);             // store the RETURNED value
        System.out.println("After addGrace      : " + nusratMark);   // now 40
    }

    // ---------------------------------------------------------
    // The methods below live INSIDE the class, but OUTSIDE main.
    // Their order doesn't matter: main can call a method written below it.
    // ---------------------------------------------------------

    // void + no parameters: does a job, gives nothing back
    public static void printLine() {
        System.out.println("--------------------------------");
    }

    // Three int parameters, returns an int
    public static int calculateTotal(int mark1, int mark2, int mark3) {
        int sum = mark1 + mark2 + mark3;   // sum is a LOCAL variable: it exists only in here
        return sum;                        // send the answer back to the caller
    }

    // Returns a double. (double) avoids integer division.
    public static double calculateAverage(int total, int subjectCount) {
        return (double) total / subjectCount;
    }

    // Several return statements: the first one that runs ends the method
    public static String gradeFromMarks(double marks) {
        if (marks >= 80) {
            return "A+";
        } else if (marks >= 70) {
            return "A";
        } else if (marks >= 60) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else if (marks >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    // A boolean method: answers a yes/no question
    public static boolean isPassed(double average) {
        return average >= 40;
    }

    // A method that CALLS other methods (reuse instead of repeat)
    public static void printReport(String name, int mark1, int mark2, int mark3) {
        int total = calculateTotal(mark1, mark2, mark3);
        double average = calculateAverage(total, 3);
        String grade = gradeFromMarks(average);

        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Total   : " + total);
        System.out.println("Average : " + average);
        System.out.println("Grade   : " + grade);

        if (isPassed(average)) {           // a method call used directly as a condition
            System.out.println("Result  : PASSED");
        } else {
            System.out.println("Result  : FAILED");
        }
        printLine();
    }

    // Pass-by-value demo: 'mark' is a COPY of the caller's variable
    public static void tryToAddGrace(int mark) {
        mark = mark + 2;                   // changes the copy only
        System.out.println("Inside tryToAddGrace: " + mark);
    }

    // The right way: return the new value and let the caller store it
    public static int addGrace(int mark) {
        return mark + 2;
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     --------------------------------
 *          STUDENT REPORT CARDS
 *     --------------------------------
 *     Quick check -> total: 255, average: 85.0, grade: A+
 *     --------------------------------
 *     Name    : Rahim
 *     Marks   : 78, 85, 92
 *     Total   : 255
 *     Average : 85.0
 *     Grade   : A+
 *     Result  : PASSED
 *     --------------------------------
 *     Name    : Karim
 *     Marks   : 72, 68, 76
 *     Total   : 216
 *     Average : 72.0
 *     Grade   : A
 *     Result  : PASSED
 *     --------------------------------
 *     Name    : Nusrat
 *     Marks   : 35, 42, 31
 *     Total   : 108
 *     Average : 36.0
 *     Grade   : F
 *     Result  : FAILED
 *     --------------------------------
 *     Inside tryToAddGrace: 40
 *     After tryToAddGrace : 38
 *     After addGrace      : 40
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The order of the output follows the order of the CALLS in main, not
 *     the order in which the methods are written. The methods below main
 *     do nothing until they are called.
 *     বাংলায়: আউটপুটের ক্রম main-এ মেথড কল করার ক্রম অনুযায়ী, মেথড
 *     কোথায় লেখা তার ওপর নয়। কল না করা পর্যন্ত কোনো মেথড চলে না।
 *
 *  2. Where the dashed lines come from: printLine() is called 3 times at
 *     the top of main, and once more at the END of every printReport()
 *     call. That is why a dashed line follows each report card.
 *     বাংলায়: ড্যাশের লাইনগুলো printLine() থেকে আসে: main-এর শুরুতে ৩
 *     বার, আর প্রতিটা printReport()-এর শেষে ১ বার।
 *
 *  3. "average: 85.0": calculateAverage() returns a double, and
 *     (double) 255 / 3 = 85.0, so it shows ".0". Karim: 216 / 3 = 72.0,
 *     grade A (72 >= 70). Nusrat: 108 / 3 = 36.0, grade F, and
 *     isPassed(36.0) returns false, so FAILED. In gradeFromMarks(), the
 *     first return that runs ends the method.
 *     বাংলায়: calculateAverage() double ফেরত দেয়, তাই 85.0। Karim-এর গড়
 *     72.0, তাই A; Nusrat-এর 36.0, তাই F আর FAILED। gradeFromMarks()-এ
 *     প্রথম যে return চলে, সেখানেই মেথড শেষ।
 *
 *  4. Pass-by-value: "Inside tryToAddGrace: 40" but
 *     "After tryToAddGrace : 38". The method got a COPY of nusratMark and
 *     changed only that copy, which vanished when the method ended. Only
 *     nusratMark = addGrace(nusratMark); changes it to 40, because the
 *     RETURNED value is stored.
 *     বাংলায়: মেথড পায় মানের একটা কপি; ভেতরে কপিটা 40 হয়েছিল, কিন্তু
 *     মেথড শেষ হতেই সেটা হারিয়ে যায়। main-এর nusratMark বদলায় শুধু তখন,
 *     যখন ফেরত আসা মানটা আবার তাতে রাখা হয়।
 *
 *  5. Common mistake: calling addGrace(nusratMark); without storing the
 *     result. The returned 40 is thrown away, and the last line would
 *     print "After addGrace      : 38".
 *     বাংলায়: শুধু addGrace(nusratMark); লিখলে ফেরত আসা 40 কোথাও রাখা হয়
 *     না, ফেলে দেওয়া হয়; তখন শেষ লাইনে 38-ই আসত।
 *
 *  6. Two compile errors to know. Delete return sum; and javac says:
 *         error: missing return statement
 *     Call calculateTotal(78, 85) with only 2 arguments, and it says:
 *         error: method calculateTotal in class Main cannot be applied to given types;
 *     because the method needs exactly 3 ints.
 *     বাংলায়: int ফেরত দেবে বলা মেথডে return না থাকলে প্রথম error আসে।
 *     ৩টা int চাওয়া মেথডে ২টা দিলে দ্বিতীয় error আসে।
 */
