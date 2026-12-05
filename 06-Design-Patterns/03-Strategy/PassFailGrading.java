// =============================================================
// PassFailGrading: concrete strategy (Practice.java, Example 1).
// Used for labs and vivas: only PASS or FAIL.
// =============================================================

public class PassFailGrading implements GradingStrategy {

    private double passMark;

    public PassFailGrading(double passMark) {
        this.passMark = passMark;
    }

    @Override
    public String grade(double marks) {
        return marks >= passMark ? "PASS" : "FAIL";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PassFailGrading.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PassFailGrading
 *
 *  That is NOT a bug. PassFailGrading is a strategy class with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PassFailGrading একটা strategy ক্লাস, এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! With new PassFailGrading(40), grade() RETURNS "PASS" or
 *  "FAIL", and ResultSheet prints:
 *       Nusrat - 86.0 -> PASS
 *       Tanvir - 72.5 -> PASS
 *       Mitu - 58.0 -> PASS
 *       Sabbir - 35.0 -> FAIL
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. condition ? a : b is the ternary operator: a short if/else that
 *     gives back a value. 35 >= 40 is false, so Sabbir gets "FAIL".
 *     বাংলায়: condition ? a : b হলো ternary operator, ছোট একটা if/else
 *     যা একটা মান ফেরত দেয়। 35 >= 40 মিথ্যা, তাই Sabbir পায় "FAIL"।
 *
 *  2. The pass mark comes in through the constructor (40 here), and the
 *     test is >=, so exactly 40 is a PASS.
 *     বাংলায়: pass mark কনস্ট্রাক্টর দিয়ে আসে (এখানে 40), আর শর্তে >=,
 *     তাই ঠিক 40 পেলেও PASS।
 */
