// =============================================================
// LetterGrading: concrete strategy (Practice.java, Example 1).
// The letter-grade scale used by most universities in Bangladesh.
// =============================================================

public class LetterGrading implements GradingStrategy {

    @Override
    public String grade(double marks) {
        if (marks >= 80) return "A+";
        if (marks >= 75) return "A";
        if (marks >= 70) return "A-";
        if (marks >= 65) return "B+";
        if (marks >= 60) return "B";
        if (marks >= 55) return "B-";
        if (marks >= 50) return "C+";
        if (marks >= 45) return "C";
        if (marks >= 40) return "D";
        return "F";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java LetterGrading.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: LetterGrading
 *
 *  That is NOT a bug. LetterGrading is a strategy class with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। LetterGrading একটা strategy ক্লাস, এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! grade() RETURNS "A+", "A-", "B-" and "F" for 86, 72.5, 58
 *  and 35. ResultSheet prints them at the end of the lines:
 *       Nusrat - 86.0 -> A+
 *       Tanvir - 72.5 -> A-
 *       Mitu - 58.0 -> B-
 *       Sabbir - 35.0 -> F
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The ORDER of the if tests matters. return ends the method at the
 *     first true test, so the highest grade is checked first. If >= 40
 *     came first, everyone with 40 or more would get "D".
 *     বাংলায়: if-গুলোর ক্রম গুরুত্বপূর্ণ। প্রথম সত্য শর্তেই return মেথড
 *     শেষ করে দেয়, তাই সবচেয়ে বড় গ্রেড আগে পরীক্ষা করা হয়। >= 40 আগে
 *     থাকলে 40-এর বেশি সবাই "D" পেত।
 *
 *  2. The tests use >=, so exactly 80 gets A+ and exactly 40 gets D.
 *     বাংলায়: শর্তে >= আছে, তাই ঠিক 80 পেলে A+, ঠিক 40 পেলে D।
 */
