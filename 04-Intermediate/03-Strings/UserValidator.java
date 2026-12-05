// =============================================================
// UserValidator.java (used by Main.java)
// A utility class (final, private constructor, static methods,
// just like you learned in 01-Static-and-Final) that checks the
// text a user types into a sign-up form.
// =============================================================

public final class UserValidator {

    public static final int MIN_USERNAME_LENGTH = 3;
    public static final int MAX_USERNAME_LENGTH = 15;

    private UserValidator() {
        // only static methods here, so no objects are needed
    }

    // Returns "OK" if the username is fine, otherwise the reason it is not.
    public static String checkUsername(String username) {
        if (username.isBlank()) {
            return "cannot be empty";
        }
        if (username.length() < MIN_USERNAME_LENGTH) {
            return "too short (min " + MIN_USERNAME_LENGTH + " characters)";
        }
        if (username.length() > MAX_USERNAME_LENGTH) {
            return "too long (max " + MAX_USERNAME_LENGTH + " characters)";
        }
        if (username.contains(" ")) {
            return "cannot contain spaces";
        }
        char first = username.charAt(0);          // index 0 = the FIRST character
        if (!Character.isLetter(first)) {
            return "must start with a letter";
        }
        return "OK";
    }

    public static boolean isValidUsername(String username) {
        // Compare strings with equals(), never with ==
        return checkUsername(username).equals("OK");
    }

    // A simple email check (real systems use stricter rules):
    // exactly one '@', something before it, a '.' somewhere after it,
    // no spaces, and it must not end with '.'
    public static boolean isValidEmail(String email) {
        int at = email.indexOf('@');              // -1 if there is no '@'
        if (at <= 0) {
            return false;                         // no '@', or '@' is the first character
        }
        if (at != email.lastIndexOf('@')) {
            return false;                         // more than one '@'
        }
        int dot = email.indexOf('.', at);         // first '.' AFTER the '@'
        if (dot == -1 || dot == at + 1) {
            return false;                         // no dot, or "@." with nothing between
        }
        return !email.contains(" ") && !email.endsWith(".");
    }

    // "rafi.ahmed@gmail.com" -> "gmail.com"
    public static String getDomain(String email) {
        return email.substring(email.indexOf('@') + 1);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java UserValidator.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: UserValidator
 *
 *  That is NOT a bug. UserValidator is a utility class with no main()
 *  method. Main.java uses it (Practice.java does not), so run that
 *  instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। UserValidator একটা utility class, এতে
 *  main() নেই। Main.java এটা ব্যবহার করে (Practice.java করে না), তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  UserValidator prints NOTHING. Every method RETURNS a value, and Main
 *  prints it:
 *     Username check : OK
 *     Email valid?   : true
 *     Email domain   : gmail.com
 *  ("OK" from checkUsername("rafi_dev99"), true from isValidEmail(...),
 *  "gmail.com" from getDomain(...).)
 *
 *  The test loops print what checkUsername() and isValidEmail() return:
 *       "ab" -> too short (min 3 characters)
 *       "9lives" -> must start with a letter
 *       "rafi dev" -> cannot contain spaces
 *       "sabbir_hossain" -> OK
 *       "mitu@yahoo.com" -> true
 *       "mitu.yahoo.com" -> false
 *       "mitu@@yahoo.com" -> false
 *       "mitu@yahoo" -> false
 *  and the suggestion line uses checkUsername("rafi_dev2026"):
 *     Suggestion: rafi_dev2026 -> OK
 *
 *  isValidUsername() is not used by Main.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. checkUsername() returns at the FIRST problem it finds, so the
 *     order of the ifs decides the message. isBlank() is checked first
 *     on purpose: charAt(0) on an empty String would crash with
 *         Exception in thread "main" java.lang.StringIndexOutOfBoundsException: Index 0 out of bounds for length 0
 *     বাংলায়: checkUsername() প্রথম যে সমস্যা পায় সেখানেই return করে,
 *     তাই if-গুলোর ক্রমই ঠিক করে কোন বার্তা আসবে। isBlank() আগে দেখা হয়,
 *     কারণ খালি String-এ charAt(0) ডাকলে ওপরের exception দিয়ে প্রোগ্রাম
 *     থেমে যেত।
 *
 *  2. How isValidEmail() rejects the bad emails:
 *       "mitu.yahoo.com"  : indexOf('@') returns -1 (not found)
 *       "mitu@@yahoo.com" : indexOf('@') is 4 but lastIndexOf('@') is 5
 *       "mitu@yahoo"      : no '.' after the '@', so indexOf gives -1
 *     বাংলায়: '@' না থাকলে indexOf() -1 দেয়; দুটো '@' থাকলে indexOf আর
 *     lastIndexOf আলাদা হয়; '@'-এর পরে '.' না থাকলেও indexOf -1 দেয়।
 *
 *  3. getDomain() uses substring(index of '@' + 1): from the character
 *     AFTER the '@' to the end, so "rafi.ahmed@gmail.com" gives
 *     "gmail.com".
 *     বাংলায়: substring() '@'-এর পরের অক্ষর থেকে শেষ পর্যন্ত কেটে নেয়,
 *     তাই ফলাফল "gmail.com"।
 *
 *  4. isValidUsername() compares with equals("OK"), never with ==. ==
 *     checks whether two Strings are the same OBJECT, not the same text.
 *     বাংলায়: isValidUsername() তুলনা করে equals("OK") দিয়ে, == দিয়ে নয়।
 *     কারণ == লেখা মিলিয়ে দেখে না, দেখে দুটো একই অবজেক্ট কি না।
 */
