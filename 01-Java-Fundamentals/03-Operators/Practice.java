// =============================================================
// Topic 03: Operators (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: The leap-year rule (worked example) ----------
        // A year is a leap year if:
        //   it is divisible by 4 AND NOT divisible by 100,
        //   OR it is divisible by 400.
        int[] years = {2024, 2025, 1900, 2000};

        System.out.println("=== Example 1: Leap Years ===");
        for (int i = 0; i < years.length; i++) {
            int year = years[i];
            boolean divBy4 = year % 4 == 0;         // % gives the remainder
            boolean divBy100 = year % 100 == 0;
            boolean divBy400 = year % 400 == 0;

            // The full rule as ONE expression (same as: (divBy4 && !divBy100) || divBy400)
            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;

            String result = isLeap ? "LEAP YEAR" : "not a leap year";
            System.out.println(year + " | by 4: " + divBy4 + " | by 100: " + divBy100
                    + " | by 400: " + divBy400 + " -> " + result);
        }
        System.out.println();

        // ---------- Example 2: Banking (compound assignment) ----------
        double balance = 15000.0;
        balance += 3000;        // deposit:  balance = balance + 3000 -> 18000.0
        balance -= 2000;        // withdraw: balance = balance - 2000 -> 16000.0
        balance *= 1.05;        // add 5% yearly interest            -> 16800.0

        double dailyLimit = balance;
        dailyLimit /= 4;        // the bank lets you take out at most 1/4 per day -> 4200.0

        double request = 5000;
        boolean approved = request > 0 && request <= dailyLimit;   // 5000 <= 4200 is false
        String message = approved ? "Approved" : "Declined: over the daily limit";

        System.out.println("=== Example 2: Bank Account ===");
        System.out.println("Balance     : " + balance);
        System.out.println("Daily limit : " + dailyLimit);
        System.out.println("Request     : " + request + " -> " + message);
        System.out.println();

        // ---------- Example 3: Student management ( / and % ) ----------
        int classMinutes = 135;
        int hours = classMinutes / 60;          // how many FULL hours: 2
        int minutes = classMinutes % 60;        // what is LEFT over: 15

        int students = 47;
        int groupSize = 6;
        int fullGroups = students / groupSize;              // 7 full groups
        int leftOver = students % groupSize;                // 5 students left over
        int groupsNeeded = fullGroups + (leftOver > 0 ? 1 : 0);   // one extra group for them

        int rollNumber = 23;
        String labGroup = rollNumber % 2 == 0 ? "A (even rolls)" : "B (odd rolls)";

        System.out.println("=== Example 3: Class Planner ===");
        System.out.println("Class length  : " + hours + " h " + minutes + " min");
        System.out.println("Full groups   : " + fullGroups + ", left over: " + leftOver);
        System.out.println("Groups needed : " + groupsNeeded);
        System.out.println("Roll " + rollNumber + " -> lab group " + labGroup);
        System.out.println();

        // ---------- Example 4: Social media (prefix vs postfix) ----------
        int likes = 99;
        System.out.println("=== Example 4: Likes ===");
        System.out.println("Postfix likes++ prints : " + likes++);   // prints 99, THEN likes becomes 100
        System.out.println("Now likes is           : " + likes);     // 100
        System.out.println("Prefix ++likes prints  : " + ++likes);   // likes becomes 101 FIRST, prints 101

        int unreadMessages = 3;
        unreadMessages--;                       // on its own line, prefix/postfix make no difference
        --unreadMessages;
        System.out.println("Unread messages        : " + unreadMessages);   // 1
        System.out.println();

        // ---------- Example 5: Concatenation and precedence traps ----------
        System.out.println("=== Example 5: Traps ===");
        System.out.println("Total: " + 0 + 11);         // text first -> everything after is joined
        System.out.println("Total: " + (0 + 11));       // brackets: add first, then join
        System.out.println(0 + 11 + " items");          // numbers first -> added, then joined
        System.out.println(2 + 3 * 4);                  // * before + -> 14
        System.out.println((2 + 3) * 4);                // brackets first -> 20
        System.out.println(20 / 2 * 5);                 // same level: left to right -> 50
        System.out.println('A' + 'B');                  // two chars are numbers: 65 + 66 = 131
        System.out.println("" + 'A' + 'B');             // starts with text -> AB
        System.out.println(true || false && false);     // && before || -> true
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Leap Years ===
 *     2024 | by 4: true | by 100: false | by 400: false -> LEAP YEAR
 *     2025 | by 4: false | by 100: false | by 400: false -> not a leap year
 *     1900 | by 4: true | by 100: true | by 400: false -> not a leap year
 *     2000 | by 4: true | by 100: true | by 400: true -> LEAP YEAR
 *
 *     === Example 2: Bank Account ===
 *     Balance     : 16800.0
 *     Daily limit : 4200.0
 *     Request     : 5000.0 -> Declined: over the daily limit
 *
 *     === Example 3: Class Planner ===
 *     Class length  : 2 h 15 min
 *     Full groups   : 7, left over: 5
 *     Groups needed : 8
 *     Roll 23 -> lab group B (odd rolls)
 *
 *     === Example 4: Likes ===
 *     Postfix likes++ prints : 99
 *     Now likes is           : 100
 *     Prefix ++likes prints  : 101
 *     Unread messages        : 1
 *
 *     === Example 5: Traps ===
 *     Total: 011
 *     Total: 11
 *     11 items
 *     14
 *     20
 *     50
 *     131
 *     AB
 *     true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: 1900 is NOT a leap year but 2000 IS. Both are divisible
 *     by 100, but only 2000 is also divisible by 400. 2024 is divisible by
 *     4 and not by 100, so it is a leap year; 2025 is not divisible by 4.
 *     The 1900 and 2000 lines are the exam favourites.
 *     বাংলায়: 1900 আর 2000 দুটোই 100 দিয়ে বিভাজ্য, কিন্তু শুধু 2000 আবার
 *     400 দিয়েও বিভাজ্য, তাই 2000 অধিবর্ষ, 1900 নয়। পরীক্ষায় এই দুটোই
 *     বেশি আসে।
 *
 *  2. Example 2: 15000 + 3000 - 2000 = 16000, then * 1.05 = 16800.0,
 *     and / 4 = 4200.0. The request was written as 5000 but prints
 *     "5000.0", because request is a double. 5000 is more than 4200, so it
 *     is declined.
 *     বাংলায়: 15000 + 3000 - 2000 = 16000, তারপর * 1.05 = 16800.0,
 *     আর / 4 = 4200.0। request ভেরিয়েবলটা double, তাই 5000 লিখলেও 5000.0
 *     ছাপা হয়। 5000, 4200-এর বেশি, তাই Declined।
 *
 *  3. Example 3: / tells how many WHOLE times, % tells what is LEFT.
 *     135 / 60 = 2 hours, 135 % 60 = 15 minutes. 47 / 6 = 7 full groups,
 *     47 % 6 = 5 students left, so 8 groups are needed. 23 % 2 is 1 (odd),
 *     so roll 23 goes to group B.
 *     বাংলায়: / বলে কতবার পুরোপুরি যায়, % বলে কত বাকি থাকে।
 *     135 মিনিট = 2 ঘণ্টা 15 মিনিট; 47 জনে 7টা পূর্ণ গ্রুপ, বাকি 5 জনের
 *     জন্য আরেকটা, মোট 8। 23 % 2 = 1 (বিজোড়), তাই গ্রুপ B।
 *
 *  4. Example 4: "likes++ prints : 99": println gets the OLD value, and
 *     likes becomes 100 right after. ++likes adds 1 FIRST (101) and then
 *     prints it. On a line of their own, unreadMessages-- and
 *     --unreadMessages do the same thing: 3 -> 2 -> 1.
 *     বাংলায়: likes++ প্রিন্টকে পুরোনো মান 99 দেয়, তারপর 100 হয়।
 *     ++likes আগে বাড়িয়ে 101 করে, তারপর ছাপে। আলাদা লাইনে একা থাকলে x--
 *     আর --x একই কাজ করে: 3 থেকে 1।
 *
 *  5. Example 5, first three lines: "Total: " + 0 + 11 prints
 *     "Total: 011", because text comes first, so 0 and 11 are joined as
 *     text. With brackets, 0 + 11 is added first: "Total: 11". In
 *     0 + 11 + " items" the numbers come first, so they are added (11) and
 *     then joined: "11 items".
 *     বাংলায়: শুরুতে লেখা থাকলে পরের সব + জোড়া লাগায়, তাই "Total: 011"।
 *     ব্র্যাকেট দিলে আগে যোগ হয়। আর শুরুতে সংখ্যা থাকলে আগে যোগ হয় (11),
 *     তারপর লেখার সাথে জোড়া লাগে।
 *
 *  6. Precedence: 2 + 3 * 4 = 14, because * comes before +.
 *     (2 + 3) * 4 = 20. 20 / 2 * 5 = 50: / and * are on the same level, so
 *     Java goes left to right (10 * 5). 'A' + 'B' = 131, because two chars
 *     are added as numbers (65 + 66). "" + 'A' + 'B' starts with text, so
 *     it prints AB. true || false && false is true, because && is done
 *     before ||.
 *     বাংলায়: * আর / আগে, + পরে; একই স্তরের হলে বাঁ থেকে ডানে। দুটো char
 *     যোগ করলে সংখ্যা হিসেবে যোগ হয় (131), কিন্তু শুরুতে "" থাকলে লেখা
 *     হয়ে AB। আর || এর আগে && হিসাব হয়, তাই উত্তর true।
 */
