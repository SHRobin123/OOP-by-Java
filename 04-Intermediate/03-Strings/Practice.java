// =============================================================
// Topic 04-03: Strings (more practice examples)
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Banking: mask an account number ----------
        // Show only the last 4 digits, like a real bank statement.
        String accountNumber = "2051340098712";
        String holder = "rahim uddin";
        double balance = 15250.5;

        int hiddenCount = accountNumber.length() - 4;
        String lastFour = accountNumber.substring(hiddenCount);   // from index 9 to the end
        String masked = "*".repeat(hiddenCount) + lastFour;      // repeat() builds "*********"

        System.out.println("=== Example 1: Bank Statement ===");
        System.out.println("Holder      : " + holder.toUpperCase());
        System.out.println("Account     : " + masked);
        System.out.println("Branch code : " + accountNumber.substring(0, 3));   // index 0, 1, 2
        System.out.println(String.format("Balance     : %.2f Tk", balance));   // always 2 decimals
        System.out.println();

        // ---------- Example 2: Student management: names ----------
        // Fix the capital letters, build initials, then sort names with compareTo().
        String rawName = "  sABBIR hossain ROBIN ";
        String[] parts = rawName.strip().split(" ");             // ["sABBIR", "hossain", "ROBIN"]
        StringBuilder initials = new StringBuilder();

        for (int i = 0; i < parts.length; i++) {
            String first = parts[i].substring(0, 1).toUpperCase();   // "N"
            String rest = parts[i].substring(1).toLowerCase();       // "usrat"
            parts[i] = first + rest;                                  // "Sabbir"
            initials.append(parts[i].charAt(0));
        }
        String fullName = String.join(" ", parts);                   // glue the parts with spaces

        System.out.println("=== Example 2: Student Names ===");
        System.out.println("Raw input : [" + rawName + "]");
        System.out.println("Full name : " + fullName);
        System.out.println("Initials  : " + initials);

        // compareTo(): negative = comes BEFORE, 0 = same, positive = comes AFTER
        System.out.println("\"Arif\".compareTo(\"Robin\") = " + "Arif".compareTo("Robin"));
        System.out.println("\"Robin\".compareTo(\"Arif\") = " + "Robin".compareTo("Arif"));
        System.out.println("\"Mitu\".compareTo(\"Mitu\")   = " + "Mitu".compareTo("Mitu"));
        System.out.println("\"Rafi\".compareTo(\"Rafiq\")  = " + "Rafi".compareTo("Rafiq"));

        // Simple bubble sort: swap two neighbours when they are in the wrong order
        String[] students = {"Rafi", "Arif", "Robin", "Mitu"};
        for (int pass = 0; pass < students.length - 1; pass++) {
            for (int i = 0; i < students.length - 1 - pass; i++) {
                if (students[i].compareTo(students[i + 1]) > 0) {
                    String temp = students[i];
                    students[i] = students[i + 1];
                    students[i + 1] = temp;
                }
            }
        }
        System.out.println("Sorted    : " + String.join(", ", students));
        System.out.println();

        // ---------- Example 3: E-commerce: a receipt with printf ----------
        // %-16s = text, left-aligned in 16 spaces
        // %4d   = whole number, right-aligned in 4 spaces
        // %10.2f = decimal number with 2 decimals, right-aligned in 10 spaces
        String[] items = {"Wireless Mouse", "USB-C Cable", "Laptop Stand"};
        int[] quantities = {2, 3, 1};
        double[] prices = {450.0, 199.5, 1250.0};
        double total = 0;

        System.out.println("=== Example 3: Shop Receipt ===");
        System.out.println(String.format("Invoice: INV-%05d", 42));   // %05d pads with zeros
        System.out.printf("%-16s %4s %10s%n", "Item", "Qty", "Amount");
        System.out.println("-".repeat(32));
        for (int i = 0; i < items.length; i++) {
            double amount = quantities[i] * prices[i];
            total = total + amount;
            System.out.printf("%-16s %4d %10.2f%n", items[i], quantities[i], amount);
        }
        System.out.println("-".repeat(32));
        System.out.printf("%-16s %4s %10.2f%n", "TOTAL", "", total);
        System.out.println();

        // ---------- Example 4: Social media: checking comments ----------
        String[] comments = {
            "Great post, @rafi!",
            "   ",
            "",
            "THIS IS AMAZING",
            "This is a stupid idea",
            "@mitu @arif check this out"
        };

        System.out.println("=== Example 4: Comment Checker ===");
        for (int i = 0; i < comments.length; i++) {
            String comment = comments[i];
            String label = "Comment " + (i + 1) + ": ";

            if (comment.isEmpty()) {              // length is 0
                System.out.println(label + "(empty) skipped");
                continue;
            }
            if (comment.isBlank()) {              // only spaces
                System.out.println(label + "(blank) skipped, isEmpty() = " + comment.isEmpty());
                continue;
            }

            String cleaned = comment.replace("stupid", "******");
            boolean shouting = comment.equals(comment.toUpperCase());

            int mentions = 0;
            String[] words = comment.split(" ");
            for (int w = 0; w < words.length; w++) {
                if (words[w].startsWith("@")) {
                    mentions++;
                }
            }
            System.out.println(label + "\"" + cleaned + "\" | mentions: " + mentions
                    + " | shouting: " + shouting);
        }
        System.out.println();

        // ---------- Example 5: StringBuilder vs += in a loop ----------
        // Build "Arif Mitu Sadia Tanvir Nadia " two ways and count the copying.
        String[] followers = {"Arif", "Mitu", "Sadia", "Tanvir", "Nadia"};

        // Way 1: String +=  (every += builds a brand-new String with ALL the old text)
        String slow = "";
        int newStrings = 0;
        int charactersCopied = 0;
        for (int i = 0; i < followers.length; i++) {
            slow += followers[i] + " ";
            newStrings++;
            charactersCopied += slow.length();   // the whole text was copied again
        }

        // Way 2: StringBuilder (ONE object that grows; append adds only the new part)
        StringBuilder fast = new StringBuilder();
        for (int i = 0; i < followers.length; i++) {
            fast.append(followers[i]).append(" ");
        }

        System.out.println("=== Example 5: StringBuilder ===");
        System.out.println("Result          : [" + fast + "]");
        System.out.println("Same text?      : " + slow.equals(fast.toString()));
        System.out.println("With +=         : " + newStrings + " new String objects, "
                + charactersCopied + " characters copied");
        System.out.println("With append()   : 1 StringBuilder, " + fast.length() + " characters added");

        // Other useful StringBuilder methods (they change the SAME object)
        StringBuilder promo = new StringBuilder("EID2026");
        promo.insert(3, "-");                    // "EID-2026"
        promo.append("-BD");                     // "EID-2026-BD"
        System.out.println("Promo code      : " + promo);
        promo.reverse();
        System.out.println("Reversed        : " + promo);

        String word = "level";
        String reversedWord = new StringBuilder(word).reverse().toString();
        System.out.println("\"" + word + "\" is a palindrome? " + word.equals(reversedWord));
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Bank Statement ===
 *     Holder      : RAHIM UDDIN
 *     Account     : *********8712
 *     Branch code : 205
 *     Balance     : 15250.50 Tk
 *
 *     === Example 2: Student Names ===
 *     Raw input : [  sABBIR hossain ROBIN ]
 *     Full name : Sabbir Hossain Robin
 *     Initials  : SHR
 *     "Arif".compareTo("Robin") = -17
 *     "Robin".compareTo("Arif") = 17
 *     "Mitu".compareTo("Mitu")   = 0
 *     "Rafi".compareTo("Rafiq")  = -1
 *     Sorted    : Arif, Mitu, Rafi, Robin
 *
 *     === Example 3: Shop Receipt ===
 *     Invoice: INV-00042
 *     Item              Qty     Amount
 *     --------------------------------
 *     Wireless Mouse      2     900.00
 *     USB-C Cable         3     598.50
 *     Laptop Stand        1    1250.00
 *     --------------------------------
 *     TOTAL                    2748.50
 *
 *     === Example 4: Comment Checker ===
 *     Comment 1: "Great post, @rafi!" | mentions: 1 | shouting: false
 *     Comment 2: (blank) skipped, isEmpty() = false
 *     Comment 3: (empty) skipped
 *     Comment 4: "THIS IS AMAZING" | mentions: 0 | shouting: true
 *     Comment 5: "This is a ****** idea" | mentions: 0 | shouting: false
 *     Comment 6: "@mitu @arif check this out" | mentions: 2 | shouting: false
 *
 *     === Example 5: StringBuilder ===
 *     Result          : [Arif Mitu Sadia Tanvir Nadia ]
 *     Same text?      : true
 *     With +=         : 5 new String objects, 83 characters copied
 *     With append()   : 1 StringBuilder, 29 characters added
 *     Promo code      : EID-2026-BD
 *     Reversed        : DB-6202-DIE
 *     "level" is a palindrome? true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: substring(9) goes from index 9 to the END ("8712").
 *     substring(0, 3) takes index 0, 1, 2; the end index is NOT
 *     included, so you get "205". %.2f always shows two decimals:
 *     15250.5 prints as "15250.50" (println alone would show 15250.5).
 *     বাংলায়: substring(9) ইনডেক্স 9 থেকে শেষ পর্যন্ত নেয়। substring(0, 3)
 *     নেয় 0, 1, 2; শেষের ইনডেক্স (3) বাদ যায়। %.2f সবসময় দুই দশমিক
 *     দেখায়, তাই 15250.50।
 *
 *  2. Example 2, compareTo(): 'A' is 65 and 'R' is 82, so
 *     "Arif".compareTo("Robin") = 65 - 82 = -17 (Arif comes first).
 *     "Rafi" vs "Rafiq": the first 4 characters are the same, so Java
 *     returns the difference in length: 4 - 5 = -1. Only the SIGN
 *     matters: negative = before, 0 = same, positive = after.
 *     বাংলায়: compareTo() প্রথম অমিল অক্ষরের মানের পার্থক্য দেয়
 *     (65 - 82 = -17)। "Rafi" আর "Rafiq"-এর প্রথম 4 অক্ষর একই, তাই
 *     দৈর্ঘ্যের পার্থক্য 4 - 5 = -1। আসল কথা চিহ্নটা: ঋণাত্মক মানে আগে,
 *     ধনাত্মক মানে পরে।
 *
 *  3. Example 3: %-16s puts the text on the LEFT of 16 spaces; %4d and
 *     %10.2f put the number on the RIGHT. That is why the columns line
 *     up. %05d pads 42 with zeros: "00042". 3 * 199.5 = 598.5 prints as
 *     "598.50".
 *     বাংলায়: %-16s লেখাকে বাঁ দিকে রাখে, %4d আর %10.2f সংখ্যাকে ডান
 *     দিকে; তাই কলামগুলো সোজা থাকে। %05d সামনে শূন্য বসায়: 00042।
 *
 *  4. Example 4: "   " (3 spaces) is NOT empty (its length is 3), but it
 *     IS blank, so Comment 2 says "(blank) skipped, isEmpty() = false".
 *     "" is empty, so Comment 3 says "(empty) skipped". "shouting" is
 *     true only when the text equals its own toUpperCase().
 *     বাংলায়: "   " খালি নয় (length 3), কিন্তু blank, তাই Comment 2-এ
 *     isEmpty() = false। "" একদম খালি (empty)। লেখাটা তার নিজের
 *     uppercase-এর সমান হলেই shouting true।
 *
 *  5. Example 5: with +=, every step copies ALL the old text into a new
 *     String: 5 + 10 + 16 + 23 + 29 = 83 characters. StringBuilder
 *     only adds the new part: 29 characters. Notice the space before
 *     "]" in "Result": a space was appended after every name.
 *     বাংলায়: += প্রতিবার পুরো লেখাটা নতুন String-এ কপি করে (মোট 83
 *     অক্ষর), আর StringBuilder শুধু নতুন অংশটা যোগ করে (29)। "]"-এর
 *     আগের স্পেসটা এসেছে প্রতিটি নামের পরে যোগ করা স্পেস থেকে।
 *
 *  6. StringBuilder methods change the SAME object: insert(3, "-")
 *     gives "EID-2026", append("-BD") gives "EID-2026-BD", and
 *     reverse() turns it into "DB-6202-DIE". A String would need a new
 *     variable for each step.
 *     বাংলায়: StringBuilder-এর মেথডগুলো একই অবজেক্টকে বদলায়, তাই নতুন
 *     ভেরিয়েবল লাগে না। String হলে প্রতিটি ধাপে নতুন String তৈরি হতো।
 */
