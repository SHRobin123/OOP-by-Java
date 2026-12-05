// =============================================================
// Topic 04-03: Strings
// Example: the sign-up form and first post of a social media
//          app (uses UserValidator.java)
//
// How to run (from this folder):
//   java Main.java
// Java finds UserValidator.java in the same folder and compiles
// it automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Raw input from a sign-up form
        // Users often type extra spaces and random capital letters.
        String rawUsername = "  Rafi_Dev99  ";
        String rawEmail = " Rafi.Ahmed@Gmail.COM ";

        System.out.println("=== Raw input ===");
        System.out.println("Username: [" + rawUsername + "] (length " + rawUsername.length() + ")");
        System.out.println("Email   : [" + rawEmail + "] (length " + rawEmail.length() + ")");

        // STEP 2: Strings are immutable
        // trim() does NOT change rawUsername. It returns a NEW string,
        // and here nobody saves it, so the result is simply lost.
        rawUsername.trim();
        System.out.println();
        System.out.println("=== Immutability ===");
        System.out.println("After rawUsername.trim(): [" + rawUsername + "]");   // unchanged!

        // Save the NEW strings in variables (method calls can be chained)
        String username = rawUsername.trim().toLowerCase();
        String email = rawEmail.strip().toLowerCase();
        System.out.println("username = [" + username + "] (length " + username.length() + ")");
        System.out.println("email    = [" + email + "] (length " + email.length() + ")");

        // STEP 3: Validate with the static methods of UserValidator
        System.out.println();
        System.out.println("=== Validation ===");
        System.out.println("Username check : " + UserValidator.checkUsername(username));
        System.out.println("Email valid?   : " + UserValidator.isValidEmail(email));
        System.out.println("Email domain   : " + UserValidator.getDomain(email));
        System.out.println("First letter   : " + username.charAt(0));
        System.out.println("Gmail account? : " + email.endsWith("@gmail.com"));

        System.out.println("Testing other usernames:");
        String[] testNames = {"ab", "9lives", "rafi dev", "sabbir_hossain"};
        for (int i = 0; i < testNames.length; i++) {
            System.out.println("  \"" + testNames[i] + "\" -> " + UserValidator.checkUsername(testNames[i]));
        }

        System.out.println("Testing other emails:");
        String[] testEmails = {"mitu@yahoo.com", "mitu.yahoo.com", "mitu@@yahoo.com", "mitu@yahoo"};
        for (int i = 0; i < testEmails.length; i++) {
            System.out.println("  \"" + testEmails[i] + "\" -> " + UserValidator.isValidEmail(testEmails[i]));
        }

        // STEP 4: Is the username already taken?  == vs equals()
        // takenUsername is a literal (it lives in the string pool).
        // username was BUILT while the program ran (by trim and toLowerCase),
        // so it is a different object with the same text.
        String takenUsername = "rafi_dev99";
        System.out.println();
        System.out.println("=== Comparing strings ===");
        System.out.println("username == takenUsername      : " + (username == takenUsername));
        System.out.println("username.equals(takenUsername) : " + username.equals(takenUsername));
        System.out.println("equalsIgnoreCase(\"RAFI_DEV99\") : " + username.equalsIgnoreCase("RAFI_DEV99"));

        if (username.equals(takenUsername)) {
            System.out.println("Sorry, \"" + username + "\" is already taken.");
            String suggestion = username.replace("99", "2026");   // replace returns a NEW string
            System.out.println("Suggestion: " + suggestion + " -> " + UserValidator.checkUsername(suggestion));
            username = suggestion;                                 // the variable now points to the new string
        }

        // STEP 5: The first post: find the hashtags
        String post = "Finished my first #Java project at the #CSE lab today! Loving #OOP!";
        String[] words = post.split(" ");            // cut the post at every space
        StringBuilder hashtags = new StringBuilder(); // grows without creating new strings
        int tagCount = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.startsWith("#")) {
                if (word.endsWith("!")) {
                    word = word.substring(0, word.length() - 1);   // drop the last character
                }
                if (tagCount > 0) {
                    hashtags.append(", ");
                }
                hashtags.append(word.toLowerCase());
                tagCount++;
            }
        }

        System.out.println();
        System.out.println("=== First post ===");
        System.out.println("Post        : " + post);
        System.out.println("Words       : " + words.length);
        System.out.println("Hashtags    : " + hashtags + " (" + tagCount + " found)");
        System.out.println("Talks about Java? " + post.contains("#Java"));
        System.out.println("'#' first at index " + post.indexOf('#') + ", last at index " + post.lastIndexOf('#'));

        // STEP 6: A profile card with StringBuilder and String.format
        // %-9s  = text, left-aligned in 9 spaces
        // %-22s = text, left-aligned in 22 spaces
        StringBuilder card = new StringBuilder();
        card.append("+----------------------------------+\n");
        card.append(String.format("| %-9s: %-22s|", "Username", username)).append("\n");
        card.append(String.format("| %-9s: %-22s|", "Email", email)).append("\n");
        card.append(String.format("| %-9s: %-22s|", "Hashtags", tagCount + " in first post")).append("\n");
        card.append("+----------------------------------+");

        System.out.println();
        System.out.println("=== Profile card ===");
        System.out.println(card);                     // println calls card.toString() for us

        // printf = print + format, in one step. %n means "new line".
        double averageWordLength = (double) post.replace(" ", "").length() / words.length;
        System.out.printf("Welcome, %s! Your first post has %d words.%n", username, words.length);
        System.out.printf("Average word length: %.2f characters%n", averageWordLength);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Raw input ===
 *     Username: [  Rafi_Dev99  ] (length 14)
 *     Email   : [ Rafi.Ahmed@Gmail.COM ] (length 22)
 *
 *     === Immutability ===
 *     After rawUsername.trim(): [  Rafi_Dev99  ]
 *     username = [rafi_dev99] (length 10)
 *     email    = [rafi.ahmed@gmail.com] (length 20)
 *
 *     === Validation ===
 *     Username check : OK
 *     Email valid?   : true
 *     Email domain   : gmail.com
 *     First letter   : r
 *     Gmail account? : true
 *     Testing other usernames:
 *       "ab" -> too short (min 3 characters)
 *       "9lives" -> must start with a letter
 *       "rafi dev" -> cannot contain spaces
 *       "sabbir_hossain" -> OK
 *     Testing other emails:
 *       "mitu@yahoo.com" -> true
 *       "mitu.yahoo.com" -> false
 *       "mitu@@yahoo.com" -> false
 *       "mitu@yahoo" -> false
 *
 *     === Comparing strings ===
 *     username == takenUsername      : false
 *     username.equals(takenUsername) : true
 *     equalsIgnoreCase("RAFI_DEV99") : true
 *     Sorry, "rafi_dev99" is already taken.
 *     Suggestion: rafi_dev2026 -> OK
 *
 *     === First post ===
 *     Post        : Finished my first #Java project at the #CSE lab today! Loving #OOP!
 *     Words       : 12
 *     Hashtags    : #java, #cse, #oop (3 found)
 *     Talks about Java? true
 *     '#' first at index 18, last at index 62
 *
 *     === Profile card ===
 *     +----------------------------------+
 *     | Username : rafi_dev2026          |
 *     | Email    : rafi.ahmed@gmail.com  |
 *     | Hashtags : 3 in first post       |
 *     +----------------------------------+
 *     Welcome, rafi_dev2026! Your first post has 12 words.
 *     Average word length: 4.67 characters
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The square brackets [ ] are printed only to make the spaces
 *     VISIBLE. "  Rafi_Dev99  " has length 14: 10 characters plus
 *     2 spaces on each side. length() counts spaces too.
 *     বাংলায়: [ ] বন্ধনী ছাপা হয়েছে শুধু স্পেসগুলো চোখে দেখানোর জন্য।
 *     length() স্পেসও গোনে, তাই 10টা অক্ষর + 4টা স্পেস = 14।
 *
 *  2. MOST IMPORTANT: Strings are immutable (they never change).
 *     "After rawUsername.trim(): [  Rafi_Dev99  ]" still has the
 *     spaces, because trim() returns a NEW String and nobody saved it.
 *     You must write  rawUsername = rawUsername.trim();  Then that line
 *     would print [Rafi_Dev99].
 *     বাংলায়: সবচেয়ে জরুরি কথা: String কখনো বদলায় না। trim() একটা নতুন
 *     String ফেরত দেয়, কিন্তু কেউ সেটা সংরক্ষণ করেনি, তাই স্পেসগুলো
 *     রয়ে গেছে। rawUsername = rawUsername.trim(); লিখলে তবেই
 *     [Rafi_Dev99] দেখাত।
 *
 *  3. == vs equals(): "username == takenUsername" is false, but
 *     "username.equals(takenUsername)" is true. == asks "is it the SAME
 *     object?"; equals() asks "is it the same TEXT?". username was
 *     built while the program ran, so it is a different object with
 *     the same text. Always compare Strings with equals().
 *     বাংলায়: == দেখে দুটো একই অবজেক্ট কি না; equals() দেখে লেখা একই
 *     কি না। username প্রোগ্রাম চলার সময় তৈরি, তাই আলাদা অবজেক্ট, যদিও
 *     লেখা একই। String তুলনায় সবসময় equals() ব্যবহার করো (পরীক্ষায়
 *     খুব আসে)।
 *
 *  4. Why each test fails: "ab" is shorter than 3; "9lives" does not
 *     start with a letter; "rafi dev" contains a space.
 *     "mitu.yahoo.com" has no '@', "mitu@@yahoo.com" has two, and
 *     "mitu@yahoo" has no '.' after the '@'.
 *     বাংলায়: "ab" খুব ছোট, "9lives" অক্ষর দিয়ে শুরু হয়নি, "rafi dev"-এ
 *     স্পেস আছে। ইমেইলগুলোর কোনোটায় '@' নেই, কোনোটায় দুটো, আর
 *     "mitu@yahoo"-তে '@'-এর পরে কোনো '.' নেই।
 *
 *  5. Hashtags: split(" ") cuts the post into 12 words. Only words that
 *     start with "#" are kept; "#OOP!" loses its last character with
 *     substring(0, length - 1), and all tags are made lowercase. Index
 *     counting starts at 0, so the first '#' is at index 18 (the 19th
 *     character).
 *     বাংলায়: split(" ") পোস্টটাকে 12টা শব্দে ভাগ করে। "#" দিয়ে শুরু
 *     শব্দগুলোই রাখা হয়; "#OOP!"-এর শেষের "!" substring দিয়ে বাদ দেওয়া
 *     হয়। ইনডেক্স 0 থেকে শুরু, তাই প্রথম '#' আছে 18 নম্বর ইনডেক্সে।
 *
 *  6. Formatting: %-22s pads the text with spaces to 22 characters, so
 *     the "|" at the end of every card line lines up. %.2f rounds
 *     56 / 12 = 4.666... to "4.67". The (double) cast matters: without
 *     it, 56 / 12 is integer division (4), and the line would say
 *     "Average word length: 4.00 characters".
 *     বাংলায়: %-22s লেখার পরে স্পেস বসিয়ে 22 ঘর পূরণ করে, তাই কার্ডের
 *     শেষের "|" সব লাইনে এক জায়গায় থাকে। %.2f দুই দশমিকে রাউন্ড করে
 *     (4.67)। (double) না দিলে integer division হয়ে 4.00 দেখাত।
 */
