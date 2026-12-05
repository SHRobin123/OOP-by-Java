// =============================================================
// Topic 06: Arrays (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.util.Arrays;

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Default values ----------
        // "new" creates the slots and fills them with a default value.
        // Student management: 3 empty registration slots.
        int[] rollNumbers = new int[3];          // 0, 0, 0
        double[] cgpas = new double[3];          // 0.0, 0.0, 0.0
        boolean[] feesPaid = new boolean[3];     // false, false, false
        String[] studentNames = new String[3];   // null, null, null (no text yet)

        System.out.println("=== Example 1: Default Values ===");
        System.out.println("int[]     : " + Arrays.toString(rollNumbers));
        System.out.println("double[]  : " + Arrays.toString(cgpas));
        System.out.println("boolean[] : " + Arrays.toString(feesPaid));
        System.out.println("String[]  : " + Arrays.toString(studentNames));

        // Fill the first slot
        rollNumbers[0] = 101;
        cgpas[0] = 3.75;
        feesPaid[0] = true;
        studentNames[0] = "Nusrat";
        System.out.println("After registering one student:");
        System.out.println("String[]  : " + Arrays.toString(studentNames));
        System.out.println();

        // ---------- Example 2: Product prices (e-commerce) ----------
        // A for loop with an index can CHANGE elements.
        // A for-each loop can only READ them.
        String[] products = {"Keyboard", "Mouse", "Headphones", "USB Cable"};
        double[] prices = {1500.0, 650.0, 2400.0, 250.0};

        System.out.println("=== Example 2: Product Prices ===");
        System.out.println("Before sale: " + Arrays.toString(prices));

        for (int i = 0; i < prices.length; i++) {
            prices[i] = prices[i] * 0.9;         // 10% off: writes back into the array
        }
        System.out.println("After 10%  : " + Arrays.toString(prices));

        double cartTotal = 0.0;
        for (double price : prices) {            // reading only -> for-each is perfect
            cartTotal = cartTotal + price;
        }
        System.out.println("Buy one of each: " + cartTotal);

        // Find the cheapest product (we need its index to print its name)
        int cheapest = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < prices[cheapest]) {
                cheapest = i;
            }
        }
        System.out.println("Cheapest: " + products[cheapest] + " at " + prices[cheapest]);
        System.out.println();

        // ---------- Example 3: Two names vs a real copy (banking) ----------
        // An array variable holds a REFERENCE (the address of the array),
        // not the values themselves.
        int[] balances = {5000, 12000, 800};
        int[] sameArray = balances;                          // same array, second name
        int[] realCopy = Arrays.copyOf(balances, balances.length);   // a new, separate array

        sameArray[0] = 0;                                    // changes the ONE shared array
        realCopy[1] = 99999;                                 // changes only the copy

        System.out.println("=== Example 3: Two Names vs a Real Copy ===");
        System.out.println("balances  : " + Arrays.toString(balances));
        System.out.println("sameArray : " + Arrays.toString(sameArray));
        System.out.println("realCopy  : " + Arrays.toString(realCopy));
        System.out.println("balances == sameArray : " + (balances == sameArray));
        System.out.println("balances == realCopy  : " + (balances == realCopy));
        System.out.println();

        // ---------- Example 4: Monthly sales ----------
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                           "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        int[] sales = {42000, 38500, 51000, 47250, 60300, 39900,
                       44800, 52600, 49100, 58750, 63400, 71200};

        int yearTotal = 0;
        int bestMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            yearTotal = yearTotal + sales[i];
            if (sales[i] > sales[bestMonth]) {
                bestMonth = i;
            }
        }
        double monthlyAverage = (double) yearTotal / sales.length;

        System.out.println("=== Example 4: Monthly Sales ===");
        System.out.println("Year total      : " + yearTotal);
        System.out.println("Monthly average : " + monthlyAverage);
        System.out.println("Best month      : " + months[bestMonth] + " (" + sales[bestMonth] + ")");

        // Count and list the months above the average
        int aboveCount = 0;
        System.out.print("Above average   : ");
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > monthlyAverage) {
                System.out.print(months[i] + " ");
                aboveCount++;
            }
        }
        System.out.println("(" + aboveCount + " months)");
        System.out.println();

        // ---------- Example 5: Usernames (social media) ----------
        String[] followers = {"nusrat_j", "rahim99", "tania.codes", "sabbir_bd"};

        // Linear search for a username. Compare text with .equals(), not ==
        String searchFor = "tania.codes";
        int position = -1;
        for (int i = 0; i < followers.length; i++) {
            if (followers[i].equals(searchFor)) {
                position = i;
                break;
            }
        }

        System.out.println("=== Example 5: Followers ===");
        System.out.println("Followers : " + Arrays.toString(followers));
        System.out.println(searchFor + " found at index " + position);

        // Arrays can't grow. To "add" a follower, make a bigger copy.
        followers = Arrays.copyOf(followers, followers.length + 1);   // new slot is null
        followers[followers.length - 1] = "karim.dev";                // fill the last slot
        System.out.println("New follower added: " + Arrays.toString(followers));
        System.out.println("Follower count    : " + followers.length);

        // Sort the usernames alphabetically
        Arrays.sort(followers);
        System.out.println("Sorted A to Z     : " + Arrays.toString(followers));
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Default Values ===
 *     int[]     : [0, 0, 0]
 *     double[]  : [0.0, 0.0, 0.0]
 *     boolean[] : [false, false, false]
 *     String[]  : [null, null, null]
 *     After registering one student:
 *     String[]  : [Nusrat, null, null]
 *
 *     === Example 2: Product Prices ===
 *     Before sale: [1500.0, 650.0, 2400.0, 250.0]
 *     After 10%  : [1350.0, 585.0, 2160.0, 225.0]
 *     Buy one of each: 4320.0
 *     Cheapest: USB Cable at 225.0
 *
 *     === Example 3: Two Names vs a Real Copy ===
 *     balances  : [0, 12000, 800]
 *     sameArray : [0, 12000, 800]
 *     realCopy  : [5000, 99999, 800]
 *     balances == sameArray : true
 *     balances == realCopy  : false
 *
 *     === Example 4: Monthly Sales ===
 *     Year total      : 618800
 *     Monthly average : 51566.666666666664
 *     Best month      : Dec (71200)
 *     Above average   : May Aug Oct Nov Dec (5 months)
 *
 *     === Example 5: Followers ===
 *     Followers : [nusrat_j, rahim99, tania.codes, sabbir_bd]
 *     tania.codes found at index 2
 *     New follower added: [nusrat_j, rahim99, tania.codes, sabbir_bd, karim.dev]
 *     Follower count    : 5
 *     Sorted A to Z     : [karim.dev, nusrat_j, rahim99, sabbir_bd, tania.codes]
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: new fills a new array with default values: 0 for int, 0.0
 *     for double, false for boolean, and null for String. null means
 *     "no object yet", and it prints as the word null.
 *     বাংলায়: new দিয়ে অ্যারে বানালে ডিফল্ট মান বসে: int-এ 0, double-এ
 *     0.0, boolean-এ false, String-এ null। null মানে এখনো কোনো অবজেক্ট
 *     নেই, আর এটা null শব্দ হিসেবেই ছাপা হয়।
 *
 *  2. Example 2: the index loop WRITES back into the array
 *     (prices[i] = ...), so the "After 10%" line shows the new prices:
 *     1500.0 * 0.9 = 1350.0, and so on. A for-each loop only reads; giving
 *     its variable a new value would not change the array. Buy one of
 *     each: 1350 + 585 + 2160 + 225 = 4320.0.
 *     বাংলায়: index লুপে prices[i] = ... লিখে অ্যারের মান আসলেই বদলানো
 *     হয়েছে। for-each শুধু পড়ার জন্য; তার ভেরিয়েবলে নতুন মান দিলে
 *     অ্যারে বদলায় না।
 *
 *  3. Example 3: balances and sameArray BOTH show [0, 12000, 800].
 *     sameArray = balances does NOT copy the array; it gives the SAME
 *     array a second name. realCopy is a new, separate array, so 99999
 *     appears only there. == on arrays asks "same array?", not
 *     "same values?": true for sameArray, false for realCopy.
 *     বাংলায়: sameArray = balances নতুন অ্যারে বানায় না, একই অ্যারের
 *     আরেকটা নাম দেয়; তাই একটায় বদলালে দুটোতেই দেখা যায়। Arrays.copyOf
 *     আলাদা অ্যারে বানায়। অ্যারেতে == দেখে একই অ্যারে কি না, মান একই কি
 *     না নয়।
 *
 *  4. Example 4: monthly average = 618800 / 12 = 51566.666666666664. A
 *     double prints all its digits, and the last 4 shows it is a very
 *     close value, not an exact one. To show 2 decimals, use:
 *         System.out.printf("Monthly average : %.2f%n", monthlyAverage);
 *     which prints "Monthly average : 51566.67". The month names come from
 *     print(), so "(5 months)" ends the same line.
 *     বাংলায়: double সব অঙ্ক দেখায়, আর শেষের 4 বোঝায় মানটা পুরো নিখুঁত
 *     নয়, খুব কাছাকাছি। দুই দশমিক দেখাতে printf("%.2f") ব্যবহার করো।
 *     মাসের নামগুলো print() দিয়ে এক লাইনে, তারপর একই লাইনে "(5 months)"।
 *
 *  5. Example 5: "tania.codes found at index 2" (an index, not a position:
 *     she is the 3rd follower). Arrays can't grow, so
 *     copyOf(..., length + 1) makes a NEW, bigger array; the new last slot
 *     starts as null and then gets "karim.dev". Arrays.sort() puts the
 *     Strings in A to Z order.
 *     বাংলায়: index 2 মানে তৃতীয়জন। অ্যারের আকার বাড়ানো যায় না, তাই
 *     copyOf দিয়ে এক ঘর বড় নতুন অ্যারে বানানো হয়েছে; নতুন ঘরটা প্রথমে
 *     null থাকে। Arrays.sort() String-গুলো বর্ণানুক্রমে সাজায়।
 *
 *  6. Common mistake: printing an array without Arrays.toString(). If you
 *     write "Before sale: " + prices, you get something like:
 *         Before sale: [D@44821a96
 *     [D means "array of double"; the part after @ is an object code and
 *     can be different on your computer.
 *     বাংলায়: Arrays.toString() ছাড়া সরাসরি অ্যারে ছাপলে মানগুলোর বদলে
 *     [D@... এরকম কোড আসে। @-এর পরের অংশ তোমার কম্পিউটারে আলাদা হতে পারে।
 */
