// =============================================================
// Topic 05: Loops
// Example: a savings plan (for, while, break, continue)
//          and a number-guessing game (do-while)
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: for loop -> we KNOW how many times to repeat
        // Rahim saves 2000 taka every month for 6 months.
        double balance = 0.0;
        double monthlyDeposit = 2000.0;

        System.out.println("=== STEP 1: for (6 monthly deposits) ===");
        for (int month = 1; month <= 6; month++) {
            balance = balance + monthlyDeposit;
            System.out.println("Month " + month + " : balance = " + balance);
        }
        // 'month' does not exist here any more: it lived only inside the loop.

        // STEP 2: while loop -> we DON'T know how many times
        // How many MORE months until the balance reaches the goal?
        double goal = 20000.0;
        int extraMonths = 0;                 // a counter, starts at 0

        System.out.println();
        System.out.println("=== STEP 2: while (save until the goal) ===");
        while (balance < goal) {             // checked BEFORE every round
            balance = balance + monthlyDeposit;
            extraMonths++;                   // count this month
        }
        System.out.println("Goal         : " + goal);
        System.out.println("Extra months : " + extraMonths);
        System.out.println("Balance      : " + balance);

        // STEP 3: do-while loop -> the body runs at least ONCE
        // A number-guessing game: you must guess BEFORE we can check the guess.
        // To keep the output the same every time, the secret is fixed and a
        // demo player guesses for us. The demo player always guesses the middle
        // of the range that is still possible.
        int secret = 37;     // real game: (int) (Math.random() * 100) + 1
        int low = 1;         // smallest number still possible
        int high = 100;      // biggest number still possible
        int guess;           // declared OUTSIDE the loop: the condition needs it
        int attempts = 0;

        System.out.println();
        System.out.println("=== STEP 3: do-while (guessing game) ===");
        do {
            guess = (low + high) / 2;        // real game: guess = input.nextInt();
            attempts++;

            if (guess > secret) {
                System.out.println("Attempt " + attempts + ": " + guess + " is too high");
                high = guess - 1;            // the secret must be smaller
            } else if (guess < secret) {
                System.out.println("Attempt " + attempts + ": " + guess + " is too low");
                low = guess + 1;             // the secret must be bigger
            } else {
                System.out.println("Attempt " + attempts + ": " + guess + " is correct!");
            }
        } while (guess != secret);           // note the semicolon after while(...)

        System.out.println("Found it in " + attempts + " attempts.");

        // STEP 4: break and continue
        // New plan: save 3000 a month for up to 12 months,
        // but skip month 4 (Eid expenses) and stop as soon as savings reach 10000.
        double savings = 0.0;

        System.out.println();
        System.out.println("=== STEP 4: break and continue ===");
        for (int month = 1; month <= 12; month++) {
            if (month == 4) {
                System.out.println("Month " + month + " : skipped (Eid expenses)");
                continue;                    // skip the rest of THIS round only
            }

            savings = savings + 3000;
            System.out.println("Month " + month + " : savings = " + savings);

            if (savings >= 10000) {
                System.out.println("Target reached. Stopping early.");
                break;                       // leave the loop completely
            }
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: for (6 monthly deposits) ===
 *     Month 1 : balance = 2000.0
 *     Month 2 : balance = 4000.0
 *     Month 3 : balance = 6000.0
 *     Month 4 : balance = 8000.0
 *     Month 5 : balance = 10000.0
 *     Month 6 : balance = 12000.0
 *
 *     === STEP 2: while (save until the goal) ===
 *     Goal         : 20000.0
 *     Extra months : 4
 *     Balance      : 20000.0
 *
 *     === STEP 3: do-while (guessing game) ===
 *     Attempt 1: 50 is too high
 *     Attempt 2: 25 is too low
 *     Attempt 3: 37 is correct!
 *     Found it in 3 attempts.
 *
 *     === STEP 4: break and continue ===
 *     Month 1 : savings = 3000.0
 *     Month 2 : savings = 6000.0
 *     Month 3 : savings = 9000.0
 *     Month 4 : skipped (Eid expenses)
 *     Month 5 : savings = 12000.0
 *     Target reached. Stopping early.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The output is the SAME on every run. Math.random() appears only in a
 *     comment: the secret is fixed at 37, and the demo player calculates
 *     its guesses. If you switch to the real-game line
 *     (int) (Math.random() * 100) + 1, the "Attempt" lines and the
 *     "Found it in ..." line will change from run to run.
 *     বাংলায়: প্রতিবার আউটপুট একই, কারণ Math.random() শুধু কমেন্টে আছে;
 *     secret ঠিক করা 37, আর ডেমো প্লেয়ার হিসাব করে অনুমান করে। আসল গেমের
 *     লাইন ব্যবহার করলে "Attempt" লাইনগুলো আর "Found it in ..." লাইন
 *     প্রতিবার বদলাবে।
 *
 *  2. STEP 1: the for loop runs exactly 6 times (month 1 to 6). balance is
 *     a double, so it prints 2000.0, not 2000. STEP 2 does not start from
 *     zero: it continues from 12000.0.
 *     বাংলায়: for লুপ ঠিক ৬ বার চলে। balance double, তাই 2000.0 দেখায়।
 *     STEP 2 শূন্য থেকে শুরু হয় না, STEP 1-এর 12000.0 থেকে চলে।
 *
 *  3. "Extra months : 4": 12000 -> 14000 -> 16000 -> 18000 -> 20000. At
 *     20000.0 the test balance < goal is false (20000 is not LESS than
 *     20000), so the loop stops exactly at the goal. The three lines print
 *     only once, because those println calls are AFTER the loop, not
 *     inside it.
 *     বাংলায়: 12000 থেকে 20000 যেতে ৪ রাউন্ড লাগে। 20000-এ এসে
 *     balance < goal false হয়, তাই লুপ থামে। println লাইনগুলো লুপের বাইরে
 *     (পরে), তাই শুধু শেষ ফলটা একবার ছাপা হয়।
 *
 *  4. STEP 3: the guesses are 50, 25, 37, always the middle of what is
 *     still possible. (1 + 100) / 2 = 50 (int division drops the .5). 50
 *     is too high, so the range becomes 1 to 49 and the middle is 25. 25
 *     is too low, so the range becomes 26 to 49 and the middle is 37. A
 *     do-while runs its body once BEFORE checking, which fits here: you
 *     must guess before you can test the guess.
 *     বাংলায়: প্রতিবার বাকি সীমার মাঝখান অনুমান করা হয়: 50, তারপর 25,
 *     তারপর 37। do-while আগে একবার কাজ করে, পরে শর্ত দেখে; অনুমান না করে
 *     তো যাচাই করা যায় না, তাই এখানে do-while মানানসই।
 *
 *  5. STEP 4: month 4 prints "skipped" and adds nothing: continue jumps
 *     straight to the next month. That is why month 5 shows 12000.0, not
 *     15000.0. Then 12000.0 >= 10000, so break ends the loop; months 6 to
 *     12 never run.
 *     বাংলায়: continue শুধু এই রাউন্ডের বাকিটা বাদ দেয়, তাই মাস ৪-এ কিছু
 *     জমা হয়নি, মাস ৫-এ 12000.0। তারপর 10000 ছাড়িয়ে যাওয়ায় break পুরো
 *     লুপ থামিয়ে দেয়, ৬ থেকে ১২ নম্বর মাস আর চলে না।
 *
 *  6. Common mistake: using month after the loop. It lives only inside its
 *     for loop. A System.out.println(month); after STEP 1's loop gives:
 *         error: cannot find symbol
 *           symbol:   variable month
 *     বাংলায়: month শুধু for লুপের ভেতরে থাকে। লুপের পরে ব্যবহার করলে
 *     ওপরের error আসে।
 */
