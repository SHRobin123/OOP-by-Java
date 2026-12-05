// =============================================================
// Topic 02: Data Types (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Student management (the division trap) ----------
        // Marks are whole numbers, but their average usually is not.
        String studentName = "Sabbir Hossain Robin";
        int oopMarks = 78;
        int mathMarks = 85;
        int physicsMarks = 84;
        int totalMarks = oopMarks + mathMarks + physicsMarks;   // 247

        double tooLate = totalMarks / 3;        // int / int = 82 FIRST, then stored as 82.0
        double correct = totalMarks / 3.0;      // 3.0 is a double -> decimal division

        System.out.println("=== Example 1: Student Average ===");
        System.out.println("Student         : " + studentName);
        System.out.println("Total marks     : " + totalMarks);
        System.out.println("totalMarks / 3  : " + tooLate);
        System.out.println("totalMarks / 3.0: " + correct);
        System.out.println();

        // ---------- Example 2: Banking (long and casting) ----------
        // A bank's total deposits are far bigger than int's limit (about 2.1 billion).
        long branchDeposits = 50_000_000_000L;  // 5,000 crore taka: needs long and an L
        double balance = 85_350.0;              // one customer's balance
        double interestRate = 0.065;            // 6.5% per year
        double interest = balance * interestRate;   // 5547.75
        int interestInWholeTaka = (int) interest;   // narrowing: the .75 is chopped off

        System.out.println("=== Example 2: Bank Interest ===");
        System.out.println("Branch deposits : " + branchDeposits);
        System.out.println("Balance         : " + balance);
        System.out.println("Interest        : " + interest);
        System.out.println("Whole taka only : " + interestInWholeTaka);
        System.out.println();

        // ---------- Example 3: Social media (overflow) ----------
        // True story: in 2014, "Gangnam Style" passed 2,147,483,647 views on
        // YouTube, the biggest number an int can hold. YouTube had to move its
        // view counter to a 64-bit number (a long).
        int viewsAsInt = 2_147_483_647;         // int's maximum
        long viewsAsLong = 2_147_483_647L;      // same number, stored in a long

        viewsAsInt = viewsAsInt + 1;            // one more view... overflow!
        viewsAsLong = viewsAsLong + 1;          // a long has plenty of room

        System.out.println("=== Example 3: View Counter ===");
        System.out.println("int counter  : " + viewsAsInt);
        System.out.println("long counter : " + viewsAsLong);

        // Trap: the multiplication below is done in int, and overflows
        // BEFORE the result is widened to long.
        int dailyViews = 50_000;
        long wrongTotal = dailyViews * dailyViews;          // int * int -> overflow
        long rightTotal = (long) dailyViews * dailyViews;   // long * int -> long
        System.out.println("int * int    : " + wrongTotal);
        System.out.println("long * int   : " + rightTotal);
        System.out.println();

        // ---------- Example 4: Characters are numbers (Unicode) ----------
        char letter = 'A';
        int letterCode = letter;                // 'A' is stored as 65
        char lowercase = (char) (letter + 32);  // 65 + 32 = 97 -> 'a'
        char digit = '7';
        int digitValue = digit - '0';           // '7' (55) - '0' (48) = 7
        char banglaKa = 'ক';                    // Unicode covers Bangla too
        int banglaCode = banglaKa;

        System.out.println("=== Example 4: Unicode ===");
        System.out.println("'A' code        : " + letterCode);
        System.out.println("'A' + 32 as char: " + lowercase);
        System.out.println("'7' - '0'       : " + digitValue);
        System.out.println("'ক' code        : " + banglaCode);
        System.out.println("'A' + 1         : " + ('A' + 1));           // char + int = int
        System.out.println("(char) ('A' + 1): " + (char) ('A' + 1));    // cast back to char
        System.out.println();

        // ---------- Example 5: E-commerce (limits and precision) ----------
        // A pack of 3 items costs 100 taka. What does one item cost?
        float pricePerItemF = 100f / 3;         // float: about 7 correct digits
        double pricePerItemD = 100.0 / 3;       // double: about 16 correct digits

        System.out.println("=== Example 5: Limits and Precision ===");
        System.out.println("float  100 / 3 : " + pricePerItemF);
        System.out.println("double 100 / 3 : " + pricePerItemD);
        System.out.println("byte  range : " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("short range : " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("int   range : " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long  range : " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Student Average ===
 *     Student         : Sabbir Hossain Robin
 *     Total marks     : 247
 *     totalMarks / 3  : 82.0
 *     totalMarks / 3.0: 82.33333333333333
 *
 *     === Example 2: Bank Interest ===
 *     Branch deposits : 50000000000
 *     Balance         : 85350.0
 *     Interest        : 5547.75
 *     Whole taka only : 5547
 *
 *     === Example 3: View Counter ===
 *     int counter  : -2147483648
 *     long counter : 2147483648
 *     int * int    : -1794967296
 *     long * int   : 2500000000
 *
 *     === Example 4: Unicode ===
 *     'A' code        : 65
 *     'A' + 32 as char: a
 *     '7' - '0'       : 7
 *     'ক' code        : 2453
 *     'A' + 1         : 66
 *     (char) ('A' + 1): B
 *
 *     === Example 5: Limits and Precision ===
 *     float  100 / 3 : 33.333332
 *     double 100 / 3 : 33.333333333333336
 *     byte  range : -128 to 127
 *     short range : -32768 to 32767
 *     int   range : -2147483648 to 2147483647
 *     long  range : -9223372036854775808 to 9223372036854775807
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: "totalMarks / 3  : 82.0", not 82.333... Java does 247 / 3
 *     with two ints FIRST (answer 82), and only then stores it in the
 *     double as 82.0. Storing in a double is too late. Dividing by 3.0
 *     makes the division itself a decimal one: 82.33333333333333.
 *     বাংলায়: 247 / 3 আগে দুটো int দিয়ে হিসাব হয়ে 82 হয়, তারপর
 *     double-এ রাখার সময় 82.0 হয়; ততক্ষণে দশমিক অংশ হারিয়ে গেছে। 3.0
 *     দিয়ে ভাগ করলে ভাগটাই দশমিকে হয়, তাই 82.33333333333333।
 *
 *  2. Example 2: interest is 85350.0 * 0.065 = 5547.75. (int) chops off
 *     the .75, so "Whole taka only : 5547", not 5548. The _ in 85_350.0
 *     and in 50_000_000_000L is not printed.
 *     বাংলায়: (int) .75 অংশ কেটে ফেলে, রাউন্ড করে না, তাই 5548 নয়, 5547।
 *     সংখ্যার ভেতরের _ আউটপুটে আসে না।
 *
 *  3. Example 3: the int counter wraps around to -2147483648 (overflow),
 *     while the long counter has room and shows 2147483648.
 *     "int * int    : -1794967296": 50000 * 50000 is done in int and
 *     overflows BEFORE the answer goes into the long. (long) on one side
 *     makes Java multiply in long: 2500000000.
 *     বাংলায়: int কাউন্টার সীমা ছাড়িয়ে ঋণাত্মক হয়ে গেছে, long-এ যথেষ্ট
 *     জায়গা আছে। int * int গুণফলটা long-এ রাখার আগেই int-এর সীমা ছাড়িয়ে
 *     যায়, তাই ভুল ঋণাত্মক সংখ্যা আসে। গুণের আগে একটা পাশে (long) দিলে
 *     হিসাবটাই long-এ হয়।
 *
 *  4. Example 4: chars are numbers. 'A' is 65, so 'A' + 32 = 97 = 'a', and
 *     '7' - '0' = 55 - 48 = 7. "'A' + 1" prints 66, because char + int
 *     gives an int; (char) turns it back into B. 'ক' is 2453. If your
 *     terminal shows ? instead of ক, the terminal is not set to UTF-8; the
 *     number is still correct.
 *     বাংলায়: char আসলে সংখ্যা। char + int করলে ফল int হয়, তাই 66 ছাপা
 *     হয়; (char) দিলে আবার অক্ষর B হয়। 'ক'-এর Unicode নম্বর 2453।
 *     টার্মিনালে ক-এর জায়গায় ? দেখালে বুঝবে টার্মিনাল UTF-8-এ নেই;
 *     সংখ্যাটা তবুও ঠিক।
 *
 *  5. Example 5: float shows 33.333332 and double shows
 *     33.333333333333336. A float keeps about 7 correct digits, a double
 *     about 16. Even the double's last digit (6) is not exact: computers
 *     store decimals in binary, so most decimals are only very close. That
 *     is why double is the default choice for decimals.
 *     বাংলায়: float প্রায় ৭ ঘর পর্যন্ত নির্ভুল, double প্রায় ১৬ ঘর।
 *     double-এর শেষ অঙ্ক (6)-ও পুরো ঠিক নয়, কারণ কম্পিউটার দশমিককে
 *     বাইনারিতে রাখে, তাই বেশিরভাগ দশমিক আসলে খুব কাছাকাছি একটা মান।
 *     এজন্যই দশমিকের জন্য double-ই সাধারণ পছন্দ।
 *
 *  6. The ranges are exam favourites: byte -128 to 127, short -32768 to
 *     32767, int about -2.1 to +2.1 billion. The negative side always has
 *     one more number (-128, but only +127), because zero takes one of the
 *     places on the non-negative side.
 *     বাংলায়: পরীক্ষায় এগুলো আসে: byte -128 থেকে 127, short -32768 থেকে
 *     32767, int মোটামুটি -২১০ কোটি থেকে +২১০ কোটি। ঋণাত্মক দিকে সবসময়
 *     একটা সংখ্যা বেশি, কারণ শূন্য অ-ঋণাত্মক দিকের একটা জায়গা নিয়ে নেয়।
 */
