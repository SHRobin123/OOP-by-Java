// =============================================================
// Topic 07: Methods (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.util.Arrays;

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Number tools (isPrime, isLeapYear) ----------
        // Write the logic ONCE, then call it as many times as you like.
        System.out.println("=== Example 1: Number Tools ===");
        System.out.print("Primes up to 30: ");
        for (int n = 1; n <= 30; n++) {
            if (isPrime(n)) {                       // one short call replaces a whole nested loop
                System.out.print(n + " ");
            }
        }
        System.out.println();

        System.out.println("1900 leap year? " + isLeapYear(1900));
        System.out.println("2000 leap year? " + isLeapYear(2000));
        System.out.println("2024 leap year? " + isLeapYear(2024));
        System.out.println("2026 leap year? " + isLeapYear(2026));
        System.out.println();

        // ---------- Example 2: E-commerce totals (method overloading) ----------
        // Same name, different parameter lists: Java picks the right one.
        System.out.println("=== Example 2: Overloaded calculateTotal ===");
        double[] cart = {1200.0, 350.0, 799.0};

        System.out.println("3 notebooks at 120      : " + calculateTotal(120.0, 3));
        System.out.println("2 phones at 15000, 10%  : " + calculateTotal(15000.0, 2, 10.0));
        System.out.println("Whole cart " + Arrays.toString(cart) + " : " + calculateTotal(cart));
        System.out.println();

        // ---------- Example 3: Banking (pass-by-value) ----------
        System.out.println("=== Example 3: Pass-by-Value ===");

        // 3a: a primitive (double) -> the method gets a COPY of the value
        double balance = 5000.0;
        balance = deposit(balance, 1500.0);         // must store the returned value
        System.out.println("Balance after deposit : " + balance);

        // 3b: an array -> the method gets a copy of the REFERENCE,
        //     so both names point to the SAME array and it can change the elements
        double[] accounts = {2000.0, 750.0, 10000.0};
        System.out.println("Before monthly fee    : " + Arrays.toString(accounts));
        chargeMonthlyFee(accounts, 50.0);           // no return value needed
        System.out.println("After monthly fee     : " + Arrays.toString(accounts));
        System.out.println();

        // ---------- Example 4: Social media (methods calling methods) ----------
        System.out.println("=== Example 4: Post Summary ===");
        printPostSummary("Eid photos", 820, 95, 40);
        printPostSummary("Monday mood", 120, 8, 2);
        System.out.println();

        // ---------- Example 5: Recursion (factorial) ----------
        System.out.println("=== Example 5: Factorial ===");
        for (int n = 0; n <= 6; n++) {
            System.out.println(n + "! = " + factorial(n) + "   (loop version: " + factorialLoop(n) + ")");
        }
        System.out.println("10! = " + factorial(10));
    }

    // ===== Example 1 methods =====

    // Returns true if n is prime. Same idea as your prime-checker class.
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;                  // 0, 1 and negatives are not prime
        }
        for (int d = 2; d * d <= n; d++) { // checking up to the square root is enough
            if (n % d == 0) {
                return false;              // found a divisor: return ends the method (and the loop)
            }
        }
        return true;                       // no divisor found
    }

    // Leap year rule: divisible by 4, except centuries, unless divisible by 400
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    // ===== Example 2 methods: overloading =====

    public static double calculateTotal(double price, int quantity) {
        return price * quantity;
    }

    public static double calculateTotal(double price, int quantity, double discountPercent) {
        double subtotal = calculateTotal(price, quantity);     // reuse the first version
        return subtotal - subtotal * discountPercent / 100;
    }

    public static double calculateTotal(double[] prices) {
        double total = 0.0;
        for (double price : prices) {
            total = total + price;
        }
        return total;
    }

    // ===== Example 3 methods: pass-by-value =====

    public static double deposit(double balance, double amount) {
        return balance + amount;           // the caller decides what to do with the result
    }

    public static void chargeMonthlyFee(double[] balances, double fee) {
        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] - fee;   // changes the caller's array
        }
    }

    // ===== Example 4 methods: methods calling methods =====

    // Comments and shares count more than likes
    public static int engagementScore(int likes, int comments, int shares) {
        return likes + comments * 2 + shares * 3;
    }

    public static boolean isTrending(int score) {
        return score >= 1000;
    }

    public static void printPostSummary(String title, int likes, int comments, int shares) {
        int score = engagementScore(likes, comments, shares);   // call 1
        System.out.print(title + " -> score " + score);
        if (isTrending(score)) {                                // call 2
            System.out.println(" (TRENDING)");
        } else {
            System.out.println(" (normal)");
        }
    }

    // ===== Example 5 methods: recursion =====

    // A method that calls ITSELF on a smaller problem
    public static long factorial(int n) {
        if (n <= 1) {
            return 1;                      // base case: stops the recursion
        }
        return n * factorial(n - 1);       // recursive case: n! = n * (n - 1)!
    }

    // The same job with a loop, for comparison
    public static long factorialLoop(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result = result * i;
        }
        return result;
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Number Tools ===
 *     Primes up to 30: 2 3 5 7 11 13 17 19 23 29
 *     1900 leap year? false
 *     2000 leap year? true
 *     2024 leap year? true
 *     2026 leap year? false
 *
 *     === Example 2: Overloaded calculateTotal ===
 *     3 notebooks at 120      : 360.0
 *     2 phones at 15000, 10%  : 27000.0
 *     Whole cart [1200.0, 350.0, 799.0] : 2349.0
 *
 *     === Example 3: Pass-by-Value ===
 *     Balance after deposit : 6500.0
 *     Before monthly fee    : [2000.0, 750.0, 10000.0]
 *     After monthly fee     : [1950.0, 700.0, 9950.0]
 *
 *     === Example 4: Post Summary ===
 *     Eid photos -> score 1130 (TRENDING)
 *     Monday mood -> score 142 (normal)
 *
 *     === Example 5: Factorial ===
 *     0! = 1   (loop version: 1)
 *     1! = 1   (loop version: 1)
 *     2! = 2   (loop version: 2)
 *     3! = 6   (loop version: 6)
 *     4! = 24   (loop version: 24)
 *     5! = 120   (loop version: 120)
 *     6! = 720   (loop version: 720)
 *     10! = 3628800
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Primes up to 30": 1 is not printed, because isPrime() returns false
 *     for n < 2. The loop only tests divisors up to the square root
 *     (d * d <= n), and the first return false ends the method at once.
 *     1900 and 2026 are not leap years; 2000 and 2024 are.
 *     বাংলায়: n < 2 হলে isPrime() false দেয়, তাই 1 আসে না। return চলা
 *     মাত্র মেথড (আর তার লুপ) শেষ হয়ে যায়। 1900 আর 2026 অধিবর্ষ নয়,
 *     2000 আর 2024 অধিবর্ষ।
 *
 *  2. Example 2 (overloading): three methods share the name
 *     calculateTotal, and Java picks one by the NUMBER and TYPES of the
 *     arguments. (120.0, 3) uses the 2-parameter version: 360.0.
 *     (15000.0, 2, 10.0) uses the 3-parameter one: 30000 - 3000 = 27000.0.
 *     (cart) uses the array version: 1200 + 350 + 799 = 2349.0. All three
 *     return a double, so all end in ".0".
 *     বাংলায়: একই নামের তিনটা মেথড; কোনটা চলবে Java ঠিক করে argument-এর
 *     সংখ্যা আর টাইপ দেখে। তিনটাই double ফেরত দেয়, তাই সবগুলোর শেষে .0।
 *
 *  3. Example 3: deposit() returns 6500.0, and we store it back in
 *     balance. chargeMonthlyFee() returns nothing, yet the array changed
 *     to [1950.0, 700.0, 9950.0]. For a primitive, the method gets a copy
 *     of the VALUE. For an array, it gets a copy of the REFERENCE, so both
 *     names point to the SAME array.
 *     বাংলায়: primitive পাঠালে মেথড মানের কপি পায়, তাই ফেরত দিয়ে রাখতে
 *     হয়। অ্যারে পাঠালে মেথড পায় একই অ্যারের ঠিকানার কপি, তাই ভেতরে
 *     বদলালে main-এর অ্যারেও বদলায়।
 *
 *  4. Example 4: score = likes + comments * 2 + shares * 3. "Eid photos":
 *     820 + 190 + 120 = 1130, which is >= 1000, so TRENDING.
 *     "Monday mood": 120 + 16 + 6 = 142, so normal. print() writes the
 *     title and score, then println() finishes the SAME line with the
 *     label.
 *     বাংলায়: Eid photos-এর স্কোর 1130 (1000 বা বেশি), তাই TRENDING;
 *     Monday mood-এর 142, তাই normal। print() আর println() মিলে একটাই লাইন
 *     তৈরি করে।
 *
 *  5. Example 5: 0! and 1! are both 1 (the base case n <= 1). The
 *     recursive and the loop versions always agree. long is used because
 *     factorials grow very fast: 20! = 2432902008176640000 is the biggest
 *     that fits; 21! overflows and comes out as -4249290049419214848.
 *     বাংলায়: 0! আর 1! দুটোই 1 (base case)। দুই পদ্ধতিতে একই উত্তর।
 *     ফ্যাক্টোরিয়াল খুব দ্রুত বাড়ে, তাই long; 20! পর্যন্ত long-এ ধরে,
 *     21! overflow হয়ে ঋণাত্মক হয়ে যায়।
 *
 *  6. Common mistake: recursion with no base case never stops. Remove the
 *     if (n <= 1) part, and right after "=== Example 5: Factorial ===" the
 *     program crashes with:
 *         Exception in thread "main" java.lang.StackOverflowError
 *     বাংলায়: base case না থাকলে মেথড নিজেকে বারবার ডাকতে থাকে, থামে না;
 *     শেষে ওপরের error দিয়ে প্রোগ্রাম ভেঙে পড়ে।
 */
