// =============================================================
// Topic 04: Conditions (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Login check (.equals vs ==) ----------
        String savedUsername = "nusrat21";
        String savedPassword = "Java@2025";

        // Pretend the user typed these. new String(...) creates a brand-new
        // String object, exactly like Scanner does with keyboard input.
        String typedUsername = new String("nusrat21");
        String typedPassword = new String("Java@2025");

        System.out.println("=== Example 1: Login ===");
        System.out.println("typedUsername == savedUsername      : " + (typedUsername == savedUsername));
        System.out.println("typedUsername.equals(savedUsername) : " + typedUsername.equals(savedUsername));

        if (typedUsername.equals(savedUsername) && typedPassword.equals(savedPassword)) {
            System.out.println("Login successful. Welcome, " + typedUsername + "!");
        } else if (typedUsername.equals(savedUsername)) {
            System.out.println("Wrong password.");
        } else {
            System.out.println("No account with that username.");
        }

        // Email addresses ignore capital letters, so compare them with equalsIgnoreCase
        String savedEmail = "nusrat@example.com";
        String typedEmail = "Nusrat@Example.com";
        System.out.println("equals           : " + typedEmail.equals(savedEmail));
        System.out.println("equalsIgnoreCase : " + typedEmail.equalsIgnoreCase(savedEmail));
        System.out.println();

        // ---------- Example 2: E-commerce delivery fee (else-if + logical operators) ----------
        // Rules: free for orders of 2000+ OR premium members,
        //        otherwise 60 taka inside Dhaka and 120 taka outside.
        String[] cities = {"Dhaka", "Dhaka", "Chattogram", "Sylhet"};
        int[] amounts = {2500, 800, 800, 1500};
        boolean[] premium = {false, false, false, true};

        System.out.println("=== Example 2: Delivery Fee ===");
        for (int i = 0; i < cities.length; i++) {
            int fee;
            if (amounts[i] >= 2000 || premium[i]) {
                fee = 0;
            } else if (cities[i].equals("Dhaka")) {
                fee = 60;
            } else {
                fee = 120;
            }
            System.out.println(cities[i] + ", " + amounts[i] + " taka, premium: " + premium[i]
                    + " -> fee " + fee);
        }
        System.out.println();

        // ---------- Example 3: ATM menu (classic switch with break) ----------
        double balance = 5000.0;
        int[] choices = {1, 2, 3, 3, 7, 4};                 // buttons the customer pressed
        double[] amountsTyped = {0, 1500, 2000, 10000, 0, 0};

        System.out.println("=== Example 3: ATM ===");
        for (int i = 0; i < choices.length; i++) {
            int choice = choices[i];
            double amount = amountsTyped[i];

            switch (choice) {
                case 1:
                    System.out.println("[1] Balance: " + balance);
                    break;
                case 2:
                    balance += amount;
                    System.out.println("[2] Deposited " + amount + ". New balance: " + balance);
                    break;
                case 3:
                    if (amount <= balance) {                // a nested if inside a case
                        balance -= amount;
                        System.out.println("[3] Withdrew " + amount + ". New balance: " + balance);
                    } else {
                        System.out.println("[3] Insufficient balance for " + amount);
                    }
                    break;
                case 4:
                    System.out.println("[4] Thank you for banking with us.");
                    break;
                default:
                    System.out.println("[" + choice + "] Invalid choice");
            }
        }
        System.out.println();

        // ---------- Example 4: Fall-through (weekend in Bangladesh: Friday and Saturday) ----------
        String day = "Fri";

        System.out.println("=== Example 4: Fall-through ===");

        // Intentional fall-through: "Fri" has no code, so it falls into "Sat"
        switch (day) {
            case "Fri":
            case "Sat":
                System.out.println(day + " (classic switch)  : weekend");
                break;
            default:
                System.out.println(day + " (classic switch)  : weekday");
        }

        // The same decision with an enhanced switch: several labels, one arrow
        String dayType = switch (day) {
            case "Fri", "Sat" -> "weekend";
            case "Sun", "Mon", "Tue", "Wed", "Thu" -> "weekday";
            default -> "not a day";
        };
        System.out.println(day + " (enhanced switch) : " + dayType);

        // A BUG: the breaks are missing, so after "case 4" matches,
        // every case below it runs too.
        int rating = 4;
        System.out.println("Rating " + rating + " with missing breaks:");
        switch (rating) {
            case 5:
                System.out.println("  Excellent");
            case 4:
                System.out.println("  Good");
            case 3:
                System.out.println("  Average");
            default:
                System.out.println("  Thanks for your feedback");
        }
        System.out.println();

        // ---------- Example 5: Social media post visibility (nested if) ----------
        String postOwner = "rahim";
        String visibility = "friends";                      // "public", "friends" or "private"
        String[] viewers = {"rahim", "karim", "sakib"};
        boolean[] isFriendOfOwner = {false, true, false};

        System.out.println("=== Example 5: Who can see Rahim's post? ===");
        for (int i = 0; i < viewers.length; i++) {
            boolean canSee;
            if (viewers[i].equals(postOwner)) {
                canSee = true;                              // owners always see their own posts
            } else {
                if (visibility.equals("public")) {
                    canSee = true;
                } else if (visibility.equals("friends")) {
                    canSee = isFriendOfOwner[i];
                } else {
                    canSee = false;                         // "private"
                }
            }
            System.out.println(viewers[i] + " -> " + (canSee ? "can see it" : "cannot see it"));
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Login ===
 *     typedUsername == savedUsername      : false
 *     typedUsername.equals(savedUsername) : true
 *     Login successful. Welcome, nusrat21!
 *     equals           : false
 *     equalsIgnoreCase : true
 *
 *     === Example 2: Delivery Fee ===
 *     Dhaka, 2500 taka, premium: false -> fee 0
 *     Dhaka, 800 taka, premium: false -> fee 60
 *     Chattogram, 800 taka, premium: false -> fee 120
 *     Sylhet, 1500 taka, premium: true -> fee 0
 *
 *     === Example 3: ATM ===
 *     [1] Balance: 5000.0
 *     [2] Deposited 1500.0. New balance: 6500.0
 *     [3] Withdrew 2000.0. New balance: 4500.0
 *     [3] Insufficient balance for 10000.0
 *     [7] Invalid choice
 *     [4] Thank you for banking with us.
 *
 *     === Example 4: Fall-through ===
 *     Fri (classic switch)  : weekend
 *     Fri (enhanced switch) : weekend
 *     Rating 4 with missing breaks:
 *       Good
 *       Average
 *       Thanks for your feedback
 *
 *     === Example 5: Who can see Rahim's post? ===
 *     rahim -> can see it
 *     karim -> can see it
 *     sakib -> cannot see it
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. This program does NOT read from the keyboard. The "typed" values are
 *     written in the code (new String(...) only pretends to be user
 *     input), so the output is the same on every run.
 *     বাংলায়: এই প্রোগ্রাম কিবোর্ড থেকে কিছু পড়ে না। "typed" মানগুলো
 *     কোডেই লেখা (new String(...) শুধু ইনপুটের ভান করে), তাই প্রতিবার
 *     আউটপুট একই।
 *
 *  2. Example 1: == prints false but .equals() prints true for the same
 *     text "nusrat21". == asks "is it the SAME object?", and
 *     new String(...) made a new object, so no. .equals() asks
 *     "is the TEXT the same?", so yes. Always compare Strings with
 *     .equals(). That is why the login works.
 *     বাংলায়: == দেখে দুটো একই অবজেক্ট কি না; new String(...) নতুন
 *     অবজেক্ট বানায়, তাই false। .equals() দেখে লেখাটা একই কি না, তাই
 *     true। String তুলনা করতে সবসময় .equals() ব্যবহার করো।
 *
 *  3. "equals           : false" but "equalsIgnoreCase : true":
 *     "Nusrat@Example.com" and "nusrat@example.com" differ only in capital
 *     letters. equals() counts N and n as different; equalsIgnoreCase()
 *     does not.
 *     বাংলায়: দুটো ইমেইলে পার্থক্য শুধু বড় আর ছোট হাতের অক্ষরে। equals()
 *     N আর n-কে আলাদা ধরে, equalsIgnoreCase() ধরে না।
 *
 *  4. Example 2: Sylhet pays 0 even though it is outside Dhaka and only
 *     1500 taka, because the customer is premium. The first test uses ||,
 *     so ONE true part is enough. Chattogram (800, not premium, not Dhaka)
 *     falls to the last else: 120.
 *     বাংলায়: Sylhet-এর অর্ডার ছোট আর ঢাকার বাইরে, তবু ফি 0, কারণ সে
 *     premium; || এ একটা অংশ true হলেই যথেষ্ট। Chattogram কোনো শর্তে
 *     পড়েনি, তাই শেষের else: 120।
 *
 *  5. Example 3: the balance goes 5000.0 -> 6500.0 -> 4500.0. The 10000.0
 *     withdrawal is refused (more than 4500.0), so the balance stays
 *     4500.0. Button 7 has no case, so default prints "Invalid choice".
 *     The amounts print with .0 because amountsTyped is a double[].
 *     বাংলায়: ব্যালান্স 5000.0 -> 6500.0 -> 4500.0। 10000 তোলা যায়নি,
 *     কারণ সেটা 4500-এর বেশি। 7-এর কোনো case নেই, তাই default চলে।
 *     অ্যারেটা double[], তাই টাকার অঙ্কে .0 দেখায়।
 *
 *  6. Example 4, the missing breaks: rating 4 jumps straight to case 4 and
 *     prints "  Good". With no break, it keeps running every line below:
 *     "  Average" and "  Thanks for your feedback". "  Excellent" is NOT
 *     printed, because the switch starts at the matching case, not at the
 *     top. This fall-through is a classic exam question.
 *     বাংলায়: break না থাকায় case 4 মেলার পর নিচের সব case-এর লাইনও চলে:
 *     Good, Average, Thanks...। কিন্তু Excellent ছাপা হয় না, কারণ switch
 *     মিলে যাওয়া case থেকে শুরু করে, একদম ওপর থেকে নয়। পরীক্ষায় এটা খুব
 *     আসে।
 */
