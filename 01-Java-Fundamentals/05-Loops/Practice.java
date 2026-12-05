// =============================================================
// Topic 05: Loops (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Multiplication table (for) ----------
        // A homework helper: we know there are exactly 10 lines -> for loop.
        int number = 7;

        System.out.println("=== Example 1: Multiplication Table of " + number + " ===");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        System.out.println();

        // ---------- Example 2: Multiplication grid (nested loops) ----------
        // Outer loop = rows, inner loop = columns.
        // For EVERY row, the inner loop runs completely (5 times).
        System.out.println("=== Example 2: 1 to 5 Multiplication Grid ===");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print(row * col + "\t");   // print, NOT println: stay on this line
            }
            System.out.println();                     // row finished: go to the next line
        }
        System.out.println();

        // ---------- Example 3: Star patterns (nested loops) ----------
        int rows = 5;

        // 3a: right triangle -> row i has i stars
        System.out.println("=== Example 3a: Right Triangle ===");
        for (int i = 1; i <= rows; i++) {             // which row are we on?
            for (int j = 1; j <= i; j++) {            // print i stars on row i
                System.out.print("*");
            }
            System.out.println();
        }

        // 3b: pyramid -> row i has (rows - i) spaces, then (2 * i - 1) stars
        System.out.println("=== Example 3b: Pyramid ===");
        for (int i = 1; i <= rows; i++) {
            for (int s = 1; s <= rows - i; s++) {     // spaces push the stars to the middle
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {    // 1, 3, 5, 7, 9 stars
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        // ---------- Example 4: Prime numbers (nested loops + break) ----------
        // A number is prime if nothing from 2 to (n - 1) divides it exactly.
        // As soon as we find ONE divisor, there is no point checking more: break.
        int primeCount = 0;

        System.out.println("=== Example 4: Prime Numbers from 2 to 50 ===");
        for (int n = 2; n <= 50; n++) {
            boolean isPrime = true;                   // assume prime until proven otherwise

            for (int d = 2; d < n; d++) {
                if (n % d == 0) {                     // d divides n exactly
                    isPrime = false;
                    break;                            // leaves ONLY the inner loop
                }
            }

            if (isPrime) {
                System.out.print(n + " ");
                primeCount++;
            }
        }
        System.out.println();
        System.out.println("Total primes: " + primeCount);
        System.out.println();

        // ---------- Example 5: Social media growth (while) ----------
        // A new page has 100 followers and grows by 20% every day.
        // How many days until it has at least 1000 followers?
        // We don't know the number of days in advance -> while loop.
        int followers = 100;
        int day = 0;

        System.out.println("=== Example 5: Days Until 1000 Followers ===");
        while (followers < 1000) {
            followers = followers + followers / 5;    // +20% (integer division drops the fraction)
            day++;
            System.out.println("Day " + day + " : " + followers + " followers");
        }
        System.out.println("Reached 1000+ followers in " + day + " days.");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Multiplication Table of 7 ===
 *     7 x 1 = 7
 *     7 x 2 = 14
 *     7 x 3 = 21
 *     7 x 4 = 28
 *     7 x 5 = 35
 *     7 x 6 = 42
 *     7 x 7 = 49
 *     7 x 8 = 56
 *     7 x 9 = 63
 *     7 x 10 = 70
 *
 *     === Example 2: 1 to 5 Multiplication Grid ===
 *     1       2       3       4       5
 *     2       4       6       8       10
 *     3       6       9       12      15
 *     4       8       12      16      20
 *     5       10      15      20      25
 *
 *     === Example 3a: Right Triangle ===
 *     *
 *     **
 *     ***
 *     ****
 *     *****
 *     === Example 3b: Pyramid ===
 *         *
 *        ***
 *       *****
 *      *******
 *     *********
 *
 *     === Example 4: Prime Numbers from 2 to 50 ===
 *     2 3 5 7 11 13 17 19 23 29 31 37 41 43 47
 *     Total primes: 15
 *
 *     === Example 5: Days Until 1000 Followers ===
 *     Day 1 : 120 followers
 *     Day 2 : 144 followers
 *     Day 3 : 172 followers
 *     Day 4 : 206 followers
 *     Day 5 : 247 followers
 *     Day 6 : 296 followers
 *     Day 7 : 355 followers
 *     Day 8 : 426 followers
 *     Day 9 : 511 followers
 *     Day 10 : 613 followers
 *     Day 11 : 735 followers
 *     Day 12 : 882 followers
 *     Day 13 : 1058 followers
 *     Reached 1000+ followers in 13 days.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 2: the gaps in the grid are TAB characters ("\t"), not
 *     spaces. A tab jumps to the next column stop (every 8 characters in
 *     most terminals), so the columns line up even when the numbers have 1
 *     or 2 digits. In this comment the tabs are shown as spaces, and each
 *     row also ends with an invisible tab.
 *     বাংলায়: গ্রিডের ফাঁকগুলো স্পেস নয়, ট্যাব ("\t")। ট্যাব পরের
 *     কলাম-স্টপে (সাধারণত প্রতি ৮ ঘর) লাফ দেয়, তাই এক অঙ্ক বা দুই অঙ্কের
 *     সংখ্যা হলেও কলাম সোজা থাকে। এই কমেন্টে ট্যাবগুলো স্পেস দিয়ে দেখানো
 *     হয়েছে।
 *
 *  2. print vs println: System.out.print() stays on the same line,
 *     println() ends the line. In the grid, the inner loop prints 5
 *     numbers on one line, then the println() after it moves to the next
 *     row. For EVERY row the inner loop runs completely, so 5 rows x 5
 *     columns = 25 numbers.
 *     বাংলায়: print() একই লাইনে থাকে, println() লাইন শেষ করে। ভেতরের লুপ
 *     এক লাইনে ৫টা সংখ্যা ছাপে, তারপর println() পরের লাইনে নেয়। প্রতিটা
 *     row-র জন্য ভেতরের লুপ পুরোটা চলে: ৫ x ৫ = ২৫টা সংখ্যা।
 *
 *  3. Example 3: row i of the triangle has i stars. Row i of the pyramid
 *     has (5 - i) spaces and then (2 * i - 1) stars: row 1 is 4 spaces + 1
 *     star, row 5 is 0 spaces + 9 stars. There is no blank line between 3a
 *     and 3b, because no empty println() is called between them.
 *     বাংলায়: ত্রিভুজের i নম্বর লাইনে i টা তারা। পিরামিডে আগে (5 - i) টা
 *     স্পেস, তারপর (2 * i - 1) টা তারা। 3a আর 3b-এর মাঝে ফাঁকা println()
 *     নেই, তাই ফাঁকা লাইনও নেই।
 *
 *  4. Example 4: 15 primes from 2 to 50. break leaves only the INNER loop
 *     (it stops testing divisors); the outer loop goes on with the next n.
 *     The primes are printed with print(n + " "), so they stay on one
 *     line, with an invisible space after 47.
 *     বাংলায়: break শুধু ভেতরের লুপ থেকে বের হয়, বাইরের লুপ পরের
 *     সংখ্যায় চলে যায়। print(n + " ") ব্যবহার করায় সব মৌলিক সংখ্যা এক
 *     লাইনে আসে, শেষে 47-এর পরে একটা অদৃশ্য স্পেসও থাকে।
 *
 *  5. Example 5: followers / 5 is int division, so the fraction is
 *     dropped. Day 3: 144 / 5 = 28 (not 28.8), so 144 + 28 = 172. Day 12
 *     has 882 (still below 1000), so the loop runs once more. Day 13 has
 *     1058, the test followers < 1000 is now false, and the loop stops at
 *     13 days.
 *     বাংলায়: followers / 5 পূর্ণসংখ্যার ভাগ, তাই দশমিক বাদ যায়:
 *     144 / 5 = 28, 28.8 নয়। ১২তম দিনে 882, এখনো 1000-এর কম, তাই আরেকবার
 *     চলে; ১৩তম দিনে 1058, শর্ত false হয়ে লুপ থামে।
 */
